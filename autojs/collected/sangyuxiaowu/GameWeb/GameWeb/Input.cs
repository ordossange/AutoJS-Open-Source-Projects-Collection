using System;
using System.IO;
using System.Windows.Forms;

namespace GameWeb
{
    public partial class Input : Form
    {
        public Input()
        {
            InitializeComponent();
        }

        public string InputValue
        {
            get { return txtValue.Text.Trim(); }
        }

        public Input(string title, string message, string defaultValue = null)
            : this()
        {
            Text = title;
            lblMessage.Text = message;
            txtValue.Text = defaultValue ?? string.Empty;
            txtValue.SelectAll();
            txtValue.Focus();
        }

        private void btnOk_Click(object sender, EventArgs e)
        {
            var value = InputValue;

            if (string.IsNullOrWhiteSpace(value))
            {
                MessageBox.Show("请输入标识名称", "提示", MessageBoxButtons.OK, MessageBoxIcon.Information);
                txtValue.Focus();
                return;
            }

            if (value.IndexOfAny(Path.GetInvalidFileNameChars()) >= 0)
            {
                MessageBox.Show("标识名称包含非法字符", "提示", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                txtValue.Focus();
                return;
            }

            DialogResult = DialogResult.OK;
            Close();
        }
    }
}
