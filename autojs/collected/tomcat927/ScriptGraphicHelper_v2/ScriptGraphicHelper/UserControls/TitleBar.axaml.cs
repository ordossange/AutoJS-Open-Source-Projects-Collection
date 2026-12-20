using Avalonia.Controls;
using Avalonia.Input;
using ScriptGraphicHelper.ViewModels;
using TabItemModel = ScriptGraphicHelper.Helpers.TabItem;


namespace ScriptGraphicHelper.UserControls
{
    public partial class TitleBar : UserControl
    {
        public TitleBar()
        {
            this.InitializeComponent();
        }

        private void TabBorder_PointerPressed(object? sender, PointerPressedEventArgs e)
        {
            if (!e.GetCurrentPoint(this).Properties.IsRightButtonPressed)
            {
                return;
            }

            if (sender is not Control control)
            {
                return;
            }

            if (control.DataContext is not TabItemModel tabItem)
            {
                return;
            }

            if (this.DataContext is not MainWindowViewModel vm)
            {
                return;
            }

            var menu = new ContextMenu
            {
                Items =
                {
                    new MenuItem
                    {
                        Header = "关闭当前",
                        Command = vm.CloseTabMenuCommand,
                        CommandParameter = tabItem
                    },
                    new MenuItem
                    {
                        Header = "关闭其他",
                        Command = vm.CloseOtherTabsMenuCommand,
                        CommandParameter = tabItem
                    },
                    new MenuItem
                    {
                        Header = "关闭左侧",
                        Command = vm.CloseLeftTabsMenuCommand,
                        CommandParameter = tabItem
                    },
                    new MenuItem
                    {
                        Header = "关闭右侧",
                        Command = vm.CloseRightTabsMenuCommand,
                        CommandParameter = tabItem
                    },
                    new Separator(),
                    new MenuItem
                    {
                        Header = "全部关闭",
                        Command = vm.CloseAllTabsMenuCommand
                    }
                }
            };

            menu.Open(control);
            e.Handled = true;
        }
    }
}