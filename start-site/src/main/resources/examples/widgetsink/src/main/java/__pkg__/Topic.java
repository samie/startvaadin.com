package {{package}};

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.accordion.Accordion;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.avatar.Avatar;
import com.vaadin.flow.component.avatar.AvatarGroup;
import com.vaadin.flow.component.badge.Badge;
import com.vaadin.flow.component.badge.BadgeVariant;
import com.vaadin.flow.component.breadcrumbs.Breadcrumbs;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.card.Card;
import com.vaadin.flow.component.card.CardVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.checkbox.CheckboxGroup;
import com.vaadin.flow.component.checkbox.Switch;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.combobox.MultiSelectComboBox;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.contextmenu.ContextMenu;
import com.vaadin.flow.component.contextmenu.MenuItem;
import com.vaadin.flow.component.customfield.CustomField;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.datetimepicker.DateTimePicker;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.dnd.DragSource;
import com.vaadin.flow.component.dnd.DropTarget;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Table;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.listbox.ListBox;
import com.vaadin.flow.component.listbox.MultiSelectListBox;
import com.vaadin.flow.component.login.LoginForm;
import com.vaadin.flow.component.login.LoginOverlay;
import com.vaadin.flow.component.markdown.Markdown;
import com.vaadin.flow.component.masterdetaillayout.MasterDetailLayout;
import com.vaadin.flow.component.menubar.MenuBar;
import com.vaadin.flow.component.messages.MessageInput;
import com.vaadin.flow.component.messages.MessageList;
import com.vaadin.flow.component.messages.MessageListItem;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.popover.Popover;
import com.vaadin.flow.component.progressbar.ProgressBar;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.shared.Tooltip;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import com.vaadin.flow.component.slider.IntegerRangeSlider;
import com.vaadin.flow.component.slider.IntegerSlider;
import com.vaadin.flow.component.splitlayout.SplitLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.TabSheet;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.textfield.BigDecimalField;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.textfield.TextFieldVariant;
import com.vaadin.flow.component.timepicker.TimePicker;
import com.vaadin.flow.component.treegrid.TreeGrid;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.virtuallist.VirtualList;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.RouteParameters;
import com.vaadin.flow.server.Platform;
import com.vaadin.flow.server.Version;
import com.vaadin.flow.signals.Signal;
import com.vaadin.flow.signals.local.ValueSignal;

import {{package}}.samples.accordion.AccordionBasics;
import {{package}}.samples.applayout.AppLayoutThisApp;
import {{package}}.samples.avatar.AvatarBasics;
import {{package}}.samples.avatargroup.AvatarGroupOverflow;
import {{package}}.samples.badge.BadgeIconsNumbers;
import {{package}}.samples.badge.BadgeVariants;
import {{package}}.samples.bigdecimalfield.BigDecimalFieldExact;
import {{package}}.samples.binder.BinderReadAndWrite;
import {{package}}.samples.binder.BinderValidation;
import {{package}}.samples.breadcrumbs.BreadcrumbsBasics;
import {{package}}.samples.button.ButtonDisableOnClick;
import {{package}}.samples.button.ButtonIcons;
import {{package}}.samples.button.ButtonShortcuts;
import {{package}}.samples.button.ButtonVariants;
import {{package}}.samples.card.CardBasics;
import {{package}}.samples.card.CardMediaActions;
import {{package}}.samples.card.CardVariants;
import {{package}}.samples.checkbox.CheckboxBasics;
import {{package}}.samples.checkbox.CheckboxSelectAll;
import {{package}}.samples.checkboxgroup.CheckboxGroupBasics;
import {{package}}.samples.combobox.ComboBoxBasics;
import {{package}}.samples.combobox.ComboBoxCustomValue;
import {{package}}.samples.combobox.ComboBoxItemRenderer;
import {{package}}.samples.combobox.ComboBoxLazyData;
import {{package}}.samples.confirmdialog.ConfirmDialogBasics;
import {{package}}.samples.confirmdialog.ConfirmDialogDestructive;
import {{package}}.samples.contextmenu.ContextMenuBasics;
import {{package}}.samples.contextmenu.ContextMenuGridRows;
import {{package}}.samples.contextmenu.ContextMenuOpenOnClick;
import {{package}}.samples.customfield.CustomFieldComposite;
import {{package}}.samples.datepicker.DatePickerBasics;
import {{package}}.samples.datepicker.DatePickerLocalized;
import {{package}}.samples.datepicker.DatePickerMinMax;
import {{package}}.samples.datepicker.DatePickerWeekNumbers;
import {{package}}.samples.datetimepicker.DateTimePickerBasics;
import {{package}}.samples.datetimepicker.DateTimePickerMinMax;
import {{package}}.samples.details.DetailsBasics;
import {{package}}.samples.details.DetailsVariants;
import {{package}}.samples.dialog.DialogBasics;
import {{package}}.samples.dialog.DialogDraggable;
import {{package}}.samples.dialog.DialogHeaderFooter;
import {{package}}.samples.draganddrop.DragAndDropBetweenLists;
import {{package}}.samples.emailfield.EmailFieldValidation;
import {{package}}.samples.formlayout.FormLayoutAutoResponsive;
import {{package}}.samples.formlayout.FormLayoutColspan;
import {{package}}.samples.formlayout.FormLayoutLabelsAside;
import {{package}}.samples.grid.GridColumns;
import {{package}}.samples.grid.GridItemDetails;
import {{package}}.samples.grid.GridLazyData;
import {{package}}.samples.grid.GridRenderers;
import {{package}}.samples.grid.GridSelection;
import {{package}}.samples.grid.GridSortingFiltering;
import {{package}}.samples.horizontallayout.HorizontalLayoutAlignment;
import {{package}}.samples.horizontallayout.HorizontalLayoutExpand;
import {{package}}.samples.html.HtmlDownload;
import {{package}}.samples.html.HtmlTable;
import {{package}}.samples.html.HtmlText;
import {{package}}.samples.icon.IconColors;
import {{package}}.samples.icon.IconVaadinIcons;
import {{package}}.samples.integerfield.IntegerFieldStepper;
import {{package}}.samples.listbox.ListBoxMulti;
import {{package}}.samples.listbox.ListBoxSingle;
import {{package}}.samples.login.LoginFullPage;
import {{package}}.samples.login.LoginInlineForm;
import {{package}}.samples.markdown.MarkdownBasics;
import {{package}}.samples.markdown.MarkdownLivePreview;
import {{package}}.samples.masterdetaillayout.MasterDetailLayoutBasics;
import {{package}}.samples.menubar.MenuBarBasics;
import {{package}}.samples.menubar.MenuBarCheckable;
import {{package}}.samples.menubar.MenuBarIcons;
import {{package}}.samples.messageinput.MessageInputChat;
import {{package}}.samples.messagelist.MessageListBasics;
import {{package}}.samples.messagelist.MessageListMarkdown;
import {{package}}.samples.multiselectcombobox.MultiSelectComboBoxAutoExpand;
import {{package}}.samples.multiselectcombobox.MultiSelectComboBoxBasics;
import {{package}}.samples.notification.NotificationPositions;
import {{package}}.samples.notification.NotificationRichContent;
import {{package}}.samples.notification.NotificationVariants;
import {{package}}.samples.numberfield.NumberFieldStep;
import {{package}}.samples.numberfield.NumberFieldUnits;
import {{package}}.samples.passwordfield.PasswordFieldReveal;
import {{package}}.samples.passwordfield.PasswordFieldStrength;
import {{package}}.samples.popover.PopoverBasics;
import {{package}}.samples.popover.PopoverHover;
import {{package}}.samples.progressbar.ProgressBarBasics;
import {{package}}.samples.radiogroup.RadioGroupBasics;
import {{package}}.samples.radiogroup.RadioGroupRichItems;
import {{package}}.samples.scroller.ScrollerBasics;
import {{package}}.samples.select.SelectBasics;
import {{package}}.samples.select.SelectDisabledItems;
import {{package}}.samples.sidenav.SideNavHierarchy;
import {{package}}.samples.signals.SignalsBinding;
import {{package}}.samples.signals.SignalsComputed;
import {{package}}.samples.slider.SliderBasics;
import {{package}}.samples.slider.SliderRange;
import {{package}}.samples.splitlayout.SplitLayoutBasics;
import {{package}}.samples.splitlayout.SplitLayoutNested;
import {{package}}.samples.switchtoggle.SwitchBasics;
import {{package}}.samples.tabs.TabsBasics;
import {{package}}.samples.tabs.TabsIcons;
import {{package}}.samples.tabs.TabsVertical;
import {{package}}.samples.tabsheet.TabSheetBasics;
import {{package}}.samples.tabsheet.TabSheetVariants;
import {{package}}.samples.textarea.TextAreaAutoHeight;
import {{package}}.samples.textarea.TextAreaCounter;
import {{package}}.samples.textfield.TextFieldBasics;
import {{package}}.samples.textfield.TextFieldPrefixSuffix;
import {{package}}.samples.textfield.TextFieldValidation;
import {{package}}.samples.textfield.TextFieldValueChangeMode;
import {{package}}.samples.timepicker.TimePickerMinMax;
import {{package}}.samples.timepicker.TimePickerStep;
import {{package}}.samples.tooltip.TooltipBasics;
import {{package}}.samples.tooltip.TooltipPositions;
import {{package}}.samples.treegrid.TreeGridExpandCollapse;
import {{package}}.samples.treegrid.TreeGridHierarchy;
import {{package}}.samples.upload.UploadBasics;
import {{package}}.samples.upload.UploadFileLimits;
import {{package}}.samples.verticallayout.VerticalLayoutAlignment;
import {{package}}.samples.verticallayout.VerticalLayoutSpacing;
import {{package}}.samples.virtuallist.VirtualListBasics;
import {{package}}.samples.virtuallist.VirtualListRichItems;

/**
 * One component of the catalog: where its docs and API are, and its samples in order.
 * Add a sample by listing its class here and giving it a {@link Sample} annotation.
 */
public enum Topic {

	BUTTON("Button", Category.ACTIONS, "Buttons run actions. The variant tells how important the action is.", "components/button",
			"vaadin-button-flow", List.of(Button.class, ButtonVariant.class),
			List.of(ButtonVariants.class, ButtonIcons.class, ButtonDisableOnClick.class, ButtonShortcuts.class)),

	MENU_BAR("Menu Bar", Category.ACTIONS, "A row of commands with submenus that overflow into a menu when space runs out.", "components/menu-bar",
			"vaadin-menu-bar-flow", List.of(MenuBar.class, MenuItem.class),
			List.of(MenuBarBasics.class, MenuBarCheckable.class, MenuBarIcons.class)),

	CONTEXT_MENU("Context Menu", Category.ACTIONS, "Commands for the thing under the pointer, on right-click or long-press.", "components/context-menu",
			"vaadin-context-menu-flow", List.of(ContextMenu.class),
			List.of(ContextMenuBasics.class, ContextMenuGridRows.class, ContextMenuOpenOnClick.class)),

	TEXT_FIELD("Text Field", Category.TEXT_INPUT, "A single line of text, with a label, helper text and validation.", "components/text-field",
			"vaadin-text-field-flow", List.of(TextField.class, TextFieldVariant.class),
			List.of(TextFieldBasics.class, TextFieldValidation.class, TextFieldPrefixSuffix.class, TextFieldValueChangeMode.class)),

	TEXT_AREA("Text Area", Category.TEXT_INPUT, "Several lines of text, growing with the content.", "components/text-area",
			"vaadin-text-field-flow", List.of(TextArea.class),
			List.of(TextAreaAutoHeight.class, TextAreaCounter.class)),

	PASSWORD_FIELD("Password Field", Category.TEXT_INPUT, "Text that is hidden while typed, with a button to reveal it.", "components/password-field",
			"vaadin-text-field-flow", List.of(PasswordField.class),
			List.of(PasswordFieldReveal.class, PasswordFieldStrength.class)),

	EMAIL_FIELD("Email Field", Category.TEXT_INPUT, "An email address, checked for a valid format.", "components/email-field",
			"vaadin-text-field-flow", List.of(EmailField.class),
			List.of(EmailFieldValidation.class)),

	NUMBER_FIELD("Number Field", Category.TEXT_INPUT, "A decimal number with optional limits, step and step buttons.", "components/number-field",
			"vaadin-text-field-flow", List.of(NumberField.class),
			List.of(NumberFieldStep.class, NumberFieldUnits.class)),

	INTEGER_FIELD("Integer Field", Category.TEXT_INPUT, "A whole number, for counts and quantities.", "components/number-field",
			"vaadin-text-field-flow", List.of(IntegerField.class),
			List.of(IntegerFieldStepper.class)),

	BIG_DECIMAL_FIELD("Big Decimal Field", Category.TEXT_INPUT, "An exact decimal number, for money and measurements.", "components/number-field",
			"vaadin-text-field-flow", List.of(BigDecimalField.class),
			List.of(BigDecimalFieldExact.class)),

	CHECKBOX("Checkbox", Category.SELECTION, "A yes-or-no choice, and the indeterminate state for a partial selection.", "components/checkbox",
			"vaadin-checkbox-flow", List.of(Checkbox.class),
			List.of(CheckboxBasics.class, CheckboxSelectAll.class)),

	CHECKBOX_GROUP("Checkbox Group", Category.SELECTION, "Any number of choices from a short list.", "components/checkbox",
			"vaadin-checkbox-flow", List.of(CheckboxGroup.class),
			List.of(CheckboxGroupBasics.class)),

	SWITCH("Switch", Category.SELECTION, "A setting that turns on or off at once.", "components/switch",
			"vaadin-checkbox-flow", List.of(Switch.class),
			List.of(SwitchBasics.class)),

	RADIO_GROUP("Radio Group", Category.SELECTION, "Exactly one choice from a few options that are all visible.", "components/radio-button",
			"vaadin-radio-button-flow", List.of(RadioButtonGroup.class),
			List.of(RadioGroupBasics.class, RadioGroupRichItems.class)),

	SELECT("Select", Category.SELECTION, "One choice from a dropdown list.", "components/select",
			"vaadin-select-flow", List.of(Select.class),
			List.of(SelectBasics.class, SelectDisabledItems.class)),

	COMBO_BOX("Combo Box", Category.SELECTION, "One choice from a list that filters as you type, of any size.", "components/combo-box",
			"vaadin-combo-box-flow", List.of(ComboBox.class),
			List.of(ComboBoxBasics.class, ComboBoxCustomValue.class, ComboBoxItemRenderer.class, ComboBoxLazyData.class)),

	MULTI_SELECT_COMBO_BOX("Multi-Select Combo Box", Category.SELECTION, "Several choices from a filterable list, shown as chips.", "components/multi-select-combo-box",
			"vaadin-combo-box-flow", List.of(MultiSelectComboBox.class),
			List.of(MultiSelectComboBoxBasics.class, MultiSelectComboBoxAutoExpand.class)),

	LIST_BOX("List Box", Category.SELECTION, "One or several choices from a list that is always open.", "components/list-box",
			"vaadin-list-box-flow", List.of(ListBox.class, MultiSelectListBox.class),
			List.of(ListBoxMulti.class, ListBoxSingle.class)),

	SLIDER("Slider", Category.SELECTION, "A number, or a range of numbers, picked by dragging.", "components/slider",
			"vaadin-slider-flow", List.of(IntegerSlider.class, IntegerRangeSlider.class),
			List.of(SliderBasics.class, SliderRange.class)),

	DATE_PICKER("Date Picker", Category.DATE_TIME, "A date, typed or picked from a calendar.", "components/date-picker",
			"vaadin-date-picker-flow", List.of(DatePicker.class),
			List.of(DatePickerBasics.class, DatePickerLocalized.class, DatePickerMinMax.class, DatePickerWeekNumbers.class)),

	TIME_PICKER("Time Picker", Category.DATE_TIME, "A time of day, typed or picked from a list.", "components/time-picker",
			"vaadin-time-picker-flow", List.of(TimePicker.class),
			List.of(TimePickerMinMax.class, TimePickerStep.class)),

	DATE_TIME_PICKER("Date Time Picker", Category.DATE_TIME, "A date and a time in one field.", "components/date-time-picker",
			"vaadin-date-time-picker-flow", List.of(DateTimePicker.class),
			List.of(DateTimePickerBasics.class, DateTimePickerMinMax.class)),

	GRID("Grid", Category.DATA, "Tabular data with sorting, filtering, selection and lazy loading of any size.", "components/grid",
			"vaadin-grid-flow", List.of(Grid.class, Grid.Column.class, GridVariant.class),
			List.of(GridSortingFiltering.class, GridSelection.class, GridRenderers.class, GridLazyData.class, GridItemDetails.class, GridColumns.class)),

	TREE_GRID("Tree Grid", Category.DATA, "A grid of hierarchical data, with rows that expand into children.", "components/tree-grid",
			"vaadin-grid-flow", List.of(TreeGrid.class),
			List.of(TreeGridExpandCollapse.class, TreeGridHierarchy.class)),

	VIRTUAL_LIST("Virtual List", Category.DATA, "A long list of items that renders only what is on screen.", "components/virtual-list",
			"vaadin-virtual-list-flow", List.of(VirtualList.class),
			List.of(VirtualListBasics.class, VirtualListRichItems.class)),

	FORM_LAYOUT("Form Layout", Category.FORMS, "Fields in responsive columns, with labels above or aside.", "components/form-layout",
			"vaadin-form-layout-flow", List.of(FormLayout.class),
			List.of(FormLayoutAutoResponsive.class, FormLayoutColspan.class, FormLayoutLabelsAside.class)),

	BINDER("Binder", Category.FORMS, "Connects fields to a Java bean, with conversion and validation.", "flow/binding-data",
			"flow-data", List.of(Binder.class),
			List.of(BinderReadAndWrite.class, BinderValidation.class)),

	CUSTOM_FIELD("Custom Field", Category.FORMS, "Your own field, made of other fields, with one value.", "components/custom-field",
			"vaadin-custom-field-flow", List.of(CustomField.class),
			List.of(CustomFieldComposite.class)),

	UPLOAD("Upload", Category.FORMS, "Files sent to the server, by dropping or picking them.", "components/upload",
			"vaadin-upload-flow", List.of(Upload.class),
			List.of(UploadBasics.class, UploadFileLimits.class)),

	HORIZONTAL_LAYOUT("Horizontal Layout", Category.LAYOUTS, "Components in a row, aligned and spaced.", "components/horizontal-layout",
			"vaadin-ordered-layout-flow", List.of(HorizontalLayout.class),
			List.of(HorizontalLayoutAlignment.class, HorizontalLayoutExpand.class)),

	VERTICAL_LAYOUT("Vertical Layout", Category.LAYOUTS, "Components in a column, aligned and spaced.", "components/vertical-layout",
			"vaadin-ordered-layout-flow", List.of(VerticalLayout.class),
			List.of(VerticalLayoutAlignment.class, VerticalLayoutSpacing.class)),

	SPLIT_LAYOUT("Split Layout", Category.LAYOUTS, "Two areas with a splitter between them.", "components/split-layout",
			"vaadin-split-layout-flow", List.of(SplitLayout.class),
			List.of(SplitLayoutBasics.class, SplitLayoutNested.class)),

	SCROLLER("Scroller", Category.LAYOUTS, "A scrolling area for content taller or wider than its room.", "components/scroller",
			"vaadin-ordered-layout-flow", List.of(Scroller.class),
			List.of(ScrollerBasics.class)),

	MASTER_DETAIL_LAYOUT("Master-Detail Layout", Category.LAYOUTS, "A list and the selected item's details, side by side or overlaid.", "components/master-detail-layout",
			"vaadin-master-detail-layout-flow", List.of(MasterDetailLayout.class),
			List.of(MasterDetailLayoutBasics.class)),

	CARD("Card", Category.LAYOUTS, "A box of content about one thing, with a title, media and actions.", "components/card",
			"vaadin-card-flow", List.of(Card.class, CardVariant.class),
			List.of(CardBasics.class, CardMediaActions.class, CardVariants.class)),

	DETAILS("Details", Category.LAYOUTS, "Content behind a summary that expands on click.", "components/details",
			"vaadin-details-flow", List.of(Details.class),
			List.of(DetailsBasics.class, DetailsVariants.class)),

	ACCORDION("Accordion", Category.LAYOUTS, "Stacked panels of which one is open at a time.", "components/accordion",
			"vaadin-accordion-flow", List.of(Accordion.class),
			List.of(AccordionBasics.class)),

	TAB_SHEET("Tab Sheet", Category.LAYOUTS, "Several views behind tabs, one shown at a time.", "components/tabs",
			"vaadin-tabs-flow", List.of(TabSheet.class),
			List.of(TabSheetBasics.class, TabSheetVariants.class)),

	APP_LAYOUT("App Layout", Category.NAVIGATION, "The frame of an app: a navbar, a drawer and the content.", "components/app-layout",
			"vaadin-app-layout-flow", List.of(AppLayout.class),
			List.of(AppLayoutThisApp.class)),

	SIDE_NAV("Side Nav", Category.NAVIGATION, "The list of an app's views, with nesting, icons and badges.", "components/side-nav",
			"vaadin-side-nav-flow", List.of(SideNav.class, SideNavItem.class),
			List.of(SideNavHierarchy.class)),

	TABS("Tabs", Category.NAVIGATION, "A row or column of tabs, for switching between sections.", "components/tabs",
			"vaadin-tabs-flow", List.of(Tabs.class, Tab.class),
			List.of(TabsBasics.class, TabsIcons.class, TabsVertical.class)),

	BREADCRUMBS("Breadcrumbs", Category.NAVIGATION, "The path from the start page to the current one.", "components/breadcrumbs",
			"vaadin-breadcrumbs-flow", List.of(Breadcrumbs.class),
			List.of(BreadcrumbsBasics.class)),

	DIALOG("Dialog", Category.OVERLAYS, "A window over the page, for a task the user finishes before going on.", "components/dialog",
			"vaadin-dialog-flow", List.of(Dialog.class),
			List.of(DialogBasics.class, DialogDraggable.class, DialogHeaderFooter.class)),

	CONFIRM_DIALOG("Confirm Dialog", Category.OVERLAYS, "One question with confirm, reject and cancel answers.", "components/confirm-dialog",
			"vaadin-confirm-dialog-flow", List.of(ConfirmDialog.class),
			List.of(ConfirmDialogBasics.class, ConfirmDialogDestructive.class)),

	NOTIFICATION("Notification", Category.OVERLAYS, "A short message that tells what just happened.", "components/notification",
			"vaadin-notification-flow", List.of(Notification.class, NotificationVariant.class),
			List.of(NotificationPositions.class, NotificationRichContent.class, NotificationVariants.class)),

	POPOVER("Popover", Category.OVERLAYS, "Interactive content that opens next to its target.", "components/popover",
			"vaadin-popover-flow", List.of(Popover.class),
			List.of(PopoverBasics.class, PopoverHover.class)),

	TOOLTIP("Tooltip", Category.OVERLAYS, "A short hint on hover and focus.", "components/tooltip",
			"vaadin-flow-components-base", List.of(Tooltip.class),
			List.of(TooltipBasics.class, TooltipPositions.class)),

	PROGRESS_BAR("Progress Bar", Category.OVERLAYS, "How far a task has got, or that it is running.", "components/progress-bar",
			"vaadin-progress-bar-flow", List.of(ProgressBar.class),
			List.of(ProgressBarBasics.class)),

	LOGIN("Login", Category.OVERLAYS, "A ready-made sign-in form, inline or over the whole page.", "components/login",
			"vaadin-login-flow", List.of(LoginForm.class, LoginOverlay.class),
			List.of(LoginFullPage.class, LoginInlineForm.class)),

	AVATAR("Avatar", Category.CONTENT, "A user's picture, or their initials.", "components/avatar",
			"vaadin-avatar-flow", List.of(Avatar.class),
			List.of(AvatarBasics.class)),

	AVATAR_GROUP("Avatar Group", Category.CONTENT, "Several avatars, overlapping, for who is here.", "components/avatar",
			"vaadin-avatar-flow", List.of(AvatarGroup.class),
			List.of(AvatarGroupOverflow.class)),

	BADGE("Badge", Category.CONTENT, "A small label for a status, a category or a count.", "components/badge",
			"vaadin-badge-flow", List.of(Badge.class, BadgeVariant.class),
			List.of(BadgeIconsNumbers.class, BadgeVariants.class)),

	ICON("Icon", Category.CONTENT, "Over 600 Vaadin icons, or your own SVG.", "components/icons",
			"vaadin-icons-flow", List.of(Icon.class, VaadinIcon.class),
			List.of(IconColors.class, IconVaadinIcons.class)),

	MARKDOWN("Markdown", Category.CONTENT, "Formatted text from Markdown source.", "components/markdown",
			"vaadin-markdown-flow", List.of(Markdown.class),
			List.of(MarkdownBasics.class, MarkdownLivePreview.class)),

	HTML("HTML Elements", Category.CONTENT, "Java classes for headings, text, lists, links and tables.", "components/html-elements",
			"flow-html-components", List.of(Anchor.class, Table.class),
			List.of(HtmlDownload.class, HtmlTable.class, HtmlText.class)),

	MESSAGE_LIST("Message List", Category.MESSAGES, "A conversation, with authors, avatars and times.", "components/message-list",
			"vaadin-messages-flow", List.of(MessageList.class, MessageListItem.class),
			List.of(MessageListBasics.class, MessageListMarkdown.class)),

	MESSAGE_INPUT("Message Input", Category.MESSAGES, "A field and a button for sending a message.", "components/message-input",
			"vaadin-messages-flow", List.of(MessageInput.class),
			List.of(MessageInputChat.class)),

	DRAG_AND_DROP("Drag and Drop", Category.COMMON, "Any component made draggable, and places to drop it.", "flow/component-internals/dnd",
			"flow-dnd", List.of(DragSource.class, DropTarget.class),
			List.of(DragAndDropBetweenLists.class)),

	SIGNALS("Signals", Category.COMMON, "UI state that components bind to, with no listeners to write.", "flow/ui-state",
			"flow-server", List.of(ValueSignal.class, Signal.class),
			List.of(SignalsBinding.class, SignalsComputed.class));

	private final String title;

	private final Category category;

	private final String description;

	private final String docsPath;

	private final String artifactId;

	private final List<Class<?>> api;

	private final List<Class<? extends Component>> samples;

	Topic(String title, Category category, String description, String docsPath, String artifactId,
			List<Class<?>> api, List<Class<? extends Component>> samples) {
		this.title = title;
		this.category = category;
		this.description = description;
		this.docsPath = docsPath;
		this.artifactId = artifactId;
		this.api = api;
		this.samples = samples;
	}

	public String title() {
		return this.title;
	}

	public Category category() {
		return this.category;
	}

	public String description() {
		return this.description;
	}

	public List<Class<?>> api() {
		return this.api;
	}

	public List<Class<? extends Component>> samples() {
		return this.samples;
	}

	/** The topic's path segment, e.g. {@code text-field}. */
	public String id() {
		return name().toLowerCase(Locale.ROOT).replace('_', '-');
	}

	/** What the topic's sample class names start with, e.g. {@code TextField}. */
	public String classPrefix() {
		StringBuilder prefix = new StringBuilder();
		for (String word : name().split("_")) {
			prefix.append(word.charAt(0)).append(word.substring(1).toLowerCase(Locale.ROOT));
		}
		return prefix.toString();
	}

	public RouteParameters route() {
		return new RouteParameters(Map.of("topic", id()));
	}

	/** The Vaadin version that introduced the topic, for the recent ones. */
	public Optional<String> since() {
		return Optional.ofNullable(switch (this) {
			case BADGE, SLIDER, SIGNALS -> "25.1";
			case BREADCRUMBS -> "25.2";
			case SWITCH -> "25.3";
			default -> null;
		});
	}

	public String docsUrl() {
		return "https://vaadin.com/docs/latest/" + this.docsPath;
	}

	/** The javadoc of one of the topic's classes, for the Vaadin version the app runs on. */
	public String apiUrl(Class<?> type) {
		String version = this.artifactId.startsWith("flow-") ? Version.getFullVersion()
				: Platform.getVaadinVersion().orElse("latest");
		return "https://javadoc.io/doc/com.vaadin/" + this.artifactId + "/" + version + "/"
				+ type.getName().replace('.', '/').replace('$', '.') + ".html";
	}

}
