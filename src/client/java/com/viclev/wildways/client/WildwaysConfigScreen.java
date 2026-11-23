package com.viclev.wildways.client;

import com.viclev.wildways.Wildways;
import com.viclev.wildways.WildwaysConfig;
import com.viclev.wildways.WildwaysConfig.Setting;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

final class WildwaysConfigScreen extends Screen {
	private static final List<Setting<?>> SETTINGS = WildwaysConfig.settings();
	private static final List<String> GROUPS = SETTINGS.stream().map(Setting::group).distinct().toList();
	private static final int ROW_HEIGHT = 25;
	private final Screen parent;
	private Map<Setting<?>, String> saved;
	private final Map<Setting<?>, String> changes = new LinkedHashMap<>();
	private int groupIndex;
	private int page;
	private Component status;
	private boolean error;

	WildwaysConfigScreen(Screen parent) {
		super(Component.translatable("wildways.config.title"));
		this.parent = parent;
		try {
			this.saved = WildwaysConfig.editValues();
		} catch (IOException exception) {
			this.status = Component.translatable("wildways.config.read_error");
			this.error = true;
			Wildways.LOGGER.warn("Could not open WildWays settings", exception);
		}
	}

	@Override
	protected void init() {
		int width = Math.min(440, this.width - 20);
		int left = (this.width - width) / 2;
		int footer = this.height - 26;
		int half = (width - 4) / 2;
		this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> this.onClose())
			.bounds(left + half + 4, footer, half, 20).build());
		if (this.saved == null) return;

		this.addRenderableWidget(Button.builder(Component.translatable("wildways.config.save"), button -> this.save())
			.bounds(left, footer, half, 20).build());
		String group = GROUPS.get(this.groupIndex);
		List<Setting<?>> rows = SETTINGS.stream().filter(setting -> setting.group().equals(group)).toList();
		int rowsPerPage = Math.max(1, (this.height - 107) / ROW_HEIGHT);
		int pages = Math.ceilDiv(rows.size(), rowsPerPage);
		this.page = Math.min(this.page, pages - 1);

		this.addRenderableWidget(Button.builder(Component.literal("<"), button -> this.selectGroup(-1))
			.bounds(left, 43, 24, 20).build());
		this.addRenderableWidget(Button.builder(Component.literal(">"), button -> this.selectGroup(1))
			.bounds(left + width - 24, 43, 24, 20).build());
		this.addRenderableWidget(Button.builder(Component.translatable("wildways.config.category", label(group), this.page + 1, pages),
			button -> this.selectGroup(1)).bounds(left + 27, 43, width - 54, 20).build());

		int y = 67;
		int start = this.page * rowsPerPage;
		for (Setting<?> setting : rows.subList(start, Math.min(start + rowsPerPage, rows.size()))) {
			this.addRow(setting, left, y, width);
			y += ROW_HEIGHT;
		}
		if (pages > 1) {
			Button previous = this.addRenderableWidget(Button.builder(Component.translatable("wildways.config.previous"),
				button -> this.selectPage(-1)).bounds(left, this.height - 50, half, 20).build());
			previous.active = this.page > 0;
			Button next = this.addRenderableWidget(Button.builder(Component.translatable("wildways.config.next"),
				button -> this.selectPage(1)).bounds(left + half + 4, this.height - 50, half, 20).build());
			next.active = this.page + 1 < pages;
		}
	}

	private void addRow(Setting<?> setting, int x, int y, int width) {
		int inputWidth = Math.min(94, width / 3);
		Component name = label(setting.key());
		String value = this.changes.getOrDefault(setting, this.saved.get(setting));
		Tooltip tooltip = Tooltip.create(Component.translatable("wildways.config.default", name, setting.defaultText()));
		if (setting.isBoolean()) {
			this.addRenderableWidget(Button.builder(describeBoolean(name, value), button -> {
				String next = Boolean.toString(!Boolean.parseBoolean(this.changes.getOrDefault(setting, this.saved.get(setting))));
				this.change(setting, next);
				button.setMessage(describeBoolean(name, next));
			}).bounds(x, y, width, 20).tooltip(tooltip).build());
			return;
		}
		EditBox input = new EditBox(this.font, x + width - inputWidth, y, inputWidth, 20, name);
		input.setValue(value);
		input.setMaxLength(20);
		input.setTooltip(tooltip);
		input.setResponder(next -> this.change(setting, next));
		this.addRenderableWidget(input);
		this.addRenderableWidget(Button.builder(name, button -> this.setFocused(input))
			.bounds(x, y, width - inputWidth - 4, 20).tooltip(tooltip).build());
	}

	private static Component describeBoolean(Component name, String value) {
		return Component.translatable(Boolean.parseBoolean(value) ? "wildways.config.enabled" : "wildways.config.disabled", name);
	}

	private void change(Setting<?> setting, String value) {
		if (value.equals(this.saved.get(setting))) this.changes.remove(setting);
		else this.changes.put(setting, value);
		this.status = null;
	}

	private void selectGroup(int offset) {
		this.groupIndex = Math.floorMod(this.groupIndex + offset, GROUPS.size());
		this.page = 0;
		this.rebuildWidgets();
	}

	private void selectPage(int offset) {
		this.page += offset;
		this.rebuildWidgets();
	}

	private void save() {
		for (var entry : this.changes.entrySet()) {
			if (!entry.getKey().accepts(entry.getValue())) {
				this.status = Component.translatable("wildways.config.invalid", label(entry.getKey().key()));
				this.error = true;
				return;
			}
		}
		try {
			WildwaysConfig.saveChanges(this.changes);
			this.saved.putAll(this.changes);
			this.changes.clear();
			this.status = Component.translatable("wildways.config.saved");
			this.error = false;
		} catch (IOException exception) {
			this.status = Component.translatable("wildways.config.write_error");
			this.error = true;
			Wildways.LOGGER.warn("Could not save WildWays settings", exception);
		}
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
		super.extractRenderState(graphics, mouseX, mouseY, partialTick);
		graphics.centeredText(this.font, this.title, this.width / 2, 12, 0xFFFFFFFF);
		Component message = this.status == null ? Component.translatable("wildways.config.local") : this.status;
		graphics.centeredText(this.font, Language.getInstance().getVisualOrder(this.font.substrByWidth(message, this.width - 16)), this.width / 2, 26,
			this.status != null && this.error ? 0xFFFF8080 : 0xFFDDDDDD);
	}

	@Override
	public void onClose() {
		this.minecraft.gui.setScreen(this.parent);
	}

	private static Component label(String key) {
		String english = key.replaceAll("([a-z0-9])([A-Z])", "$1 $2");
		english = Character.toUpperCase(english.charAt(0)) + english.substring(1);
		return Component.translatableWithFallback("wildways.config.label." + key, english);
	}
}
