namespace GameWeb
{
    partial class Main
    {
        /// <summary>
        /// 必需的设计器变量。
        /// </summary>
        private System.ComponentModel.IContainer components = null;

        /// <summary>
        /// 清理所有正在使用的资源。
        /// </summary>
        /// <param name="disposing">如果应释放托管资源，为 true；否则为 false。</param>
        protected override void Dispose(bool disposing)
        {
            if (disposing && (components != null))
            {
                components.Dispose();
            }
            base.Dispose(disposing);
        }

        #region Windows 窗体设计器生成的代码

        /// <summary>
        /// 设计器支持所需的方法 - 不要修改
        /// 使用代码编辑器修改此方法的内容。
        /// </summary>
        private void InitializeComponent()
        {
            System.ComponentModel.ComponentResourceManager resources = new System.ComponentModel.ComponentResourceManager(typeof(Main));
            this.toolStrip = new System.Windows.Forms.ToolStrip();
            this.toolStripSeparator2 = new System.Windows.Forms.ToolStripSeparator();
            this.txtUrl = new GameWeb.ToolStripSpringTextBox();
            this.btnGo = new System.Windows.Forms.ToolStripButton();
            this.toolStripLabel1 = new System.Windows.Forms.ToolStripLabel();
            this.toolStripDropDownButton1 = new System.Windows.Forms.ToolStripDropDownButton();
            this.打开调试ToolStripMenuItem = new System.Windows.Forms.ToolStripMenuItem();
            this.web调试ToolStripMenuItem = new System.Windows.Forms.ToolStripMenuItem();
            this.本地注入ToolStripMenuItem = new System.Windows.Forms.ToolStripMenuItem();
            this.新建标识ToolStripMenuItem = new System.Windows.Forms.ToolStripMenuItem();
            this.webMain = new Microsoft.Web.WebView2.WinForms.WebView2();
            this.txtPanel = new System.Windows.Forms.Panel();
            this.btnHide = new System.Windows.Forms.PictureBox();
            this.txtRes = new System.Windows.Forms.TextBox();
            this.打开标识ToolStripMenuItem = new System.Windows.Forms.ToolStripMenuItem();
            this.toolStrip.SuspendLayout();
            ((System.ComponentModel.ISupportInitialize)(this.webMain)).BeginInit();
            this.txtPanel.SuspendLayout();
            ((System.ComponentModel.ISupportInitialize)(this.btnHide)).BeginInit();
            this.SuspendLayout();
            // 
            // toolStrip
            // 
            this.toolStrip.ImageScalingSize = new System.Drawing.Size(24, 24);
            this.toolStrip.Items.AddRange(new System.Windows.Forms.ToolStripItem[] {
            this.toolStripSeparator2,
            this.txtUrl,
            this.btnGo,
            this.toolStripLabel1,
            this.toolStripDropDownButton1});
            this.toolStrip.Location = new System.Drawing.Point(0, 0);
            this.toolStrip.Name = "toolStrip";
            this.toolStrip.Size = new System.Drawing.Size(1258, 33);
            this.toolStrip.TabIndex = 13;
            this.toolStrip.Text = "toolStrip1";
            // 
            // toolStripSeparator2
            // 
            this.toolStripSeparator2.Name = "toolStripSeparator2";
            this.toolStripSeparator2.Size = new System.Drawing.Size(6, 33);
            // 
            // txtUrl
            // 
            this.txtUrl.Font = new System.Drawing.Font("Microsoft YaHei UI", 9F);
            this.txtUrl.Name = "txtUrl";
            this.txtUrl.Size = new System.Drawing.Size(1095, 33);
            this.txtUrl.KeyDown += new System.Windows.Forms.KeyEventHandler(this.txtUrl_KeyDown);
            // 
            // btnGo
            // 
            this.btnGo.DisplayStyle = System.Windows.Forms.ToolStripItemDisplayStyle.Image;
            this.btnGo.Image = ((System.Drawing.Image)(resources.GetObject("btnGo.Image")));
            this.btnGo.ImageTransparentColor = System.Drawing.Color.Magenta;
            this.btnGo.Name = "btnGo";
            this.btnGo.Size = new System.Drawing.Size(34, 28);
            this.btnGo.Text = "前往";
            this.btnGo.Click += new System.EventHandler(this.btnGo_Click);
            // 
            // toolStripLabel1
            // 
            this.toolStripLabel1.Name = "toolStripLabel1";
            this.toolStripLabel1.Size = new System.Drawing.Size(15, 28);
            this.toolStripLabel1.Text = " ";
            // 
            // toolStripDropDownButton1
            // 
            this.toolStripDropDownButton1.DisplayStyle = System.Windows.Forms.ToolStripItemDisplayStyle.Image;
            this.toolStripDropDownButton1.DropDownItems.AddRange(new System.Windows.Forms.ToolStripItem[] {
            this.打开调试ToolStripMenuItem,
            this.web调试ToolStripMenuItem,
            this.本地注入ToolStripMenuItem,
            this.新建标识ToolStripMenuItem,
            this.打开标识ToolStripMenuItem});
            this.toolStripDropDownButton1.Image = ((System.Drawing.Image)(resources.GetObject("toolStripDropDownButton1.Image")));
            this.toolStripDropDownButton1.ImageTransparentColor = System.Drawing.Color.Magenta;
            this.toolStripDropDownButton1.Name = "toolStripDropDownButton1";
            this.toolStripDropDownButton1.Size = new System.Drawing.Size(42, 28);
            this.toolStripDropDownButton1.Text = "toolStripDropDownButton1";
            // 
            // 打开调试ToolStripMenuItem
            // 
            this.打开调试ToolStripMenuItem.Name = "打开调试ToolStripMenuItem";
            this.打开调试ToolStripMenuItem.Size = new System.Drawing.Size(270, 34);
            this.打开调试ToolStripMenuItem.Text = "打开调试";
            this.打开调试ToolStripMenuItem.Click += new System.EventHandler(this.btnDebug_Click);
            // 
            // web调试ToolStripMenuItem
            // 
            this.web调试ToolStripMenuItem.Name = "web调试ToolStripMenuItem";
            this.web调试ToolStripMenuItem.Size = new System.Drawing.Size(270, 34);
            this.web调试ToolStripMenuItem.Text = "Web 调试";
            this.web调试ToolStripMenuItem.Click += new System.EventHandler(this.btnExt_Click);
            // 
            // 本地注入ToolStripMenuItem
            // 
            this.本地注入ToolStripMenuItem.Name = "本地注入ToolStripMenuItem";
            this.本地注入ToolStripMenuItem.Size = new System.Drawing.Size(270, 34);
            this.本地注入ToolStripMenuItem.Text = "本地注入";
            this.本地注入ToolStripMenuItem.Click += new System.EventHandler(this.btnAddJS_Click);
            // 
            // 新建标识ToolStripMenuItem
            // 
            this.新建标识ToolStripMenuItem.Name = "新建标识ToolStripMenuItem";
            this.新建标识ToolStripMenuItem.Size = new System.Drawing.Size(270, 34);
            this.新建标识ToolStripMenuItem.Text = "新建标识";
            this.新建标识ToolStripMenuItem.Click += new System.EventHandler(this.新建标识ToolStripMenuItem_Click);
            // 
            // webMain
            // 
            this.webMain.AllowExternalDrop = true;
            this.webMain.CreationProperties = null;
            this.webMain.DefaultBackgroundColor = System.Drawing.Color.White;
            this.webMain.Location = new System.Drawing.Point(358, 78);
            this.webMain.Margin = new System.Windows.Forms.Padding(4);
            this.webMain.Name = "webMain";
            this.webMain.Padding = new System.Windows.Forms.Padding(35, 0, 0, 0);
            this.webMain.Size = new System.Drawing.Size(500, 200);
            this.webMain.TabIndex = 15;
            this.webMain.ZoomFactor = 1D;
            // 
            // txtPanel
            // 
            this.txtPanel.Controls.Add(this.btnHide);
            this.txtPanel.Controls.Add(this.txtRes);
            this.txtPanel.Dock = System.Windows.Forms.DockStyle.Bottom;
            this.txtPanel.Location = new System.Drawing.Point(0, 644);
            this.txtPanel.Name = "txtPanel";
            this.txtPanel.Size = new System.Drawing.Size(1258, 100);
            this.txtPanel.TabIndex = 16;
            this.txtPanel.Visible = false;
            // 
            // btnHide
            // 
            this.btnHide.BackgroundImage = ((System.Drawing.Image)(resources.GetObject("btnHide.BackgroundImage")));
            this.btnHide.BackgroundImageLayout = System.Windows.Forms.ImageLayout.Zoom;
            this.btnHide.Location = new System.Drawing.Point(1228, 3);
            this.btnHide.Name = "btnHide";
            this.btnHide.Size = new System.Drawing.Size(20, 20);
            this.btnHide.TabIndex = 1;
            this.btnHide.TabStop = false;
            this.btnHide.Click += new System.EventHandler(this.btnHide_Click);
            // 
            // txtRes
            // 
            this.txtRes.BorderStyle = System.Windows.Forms.BorderStyle.None;
            this.txtRes.Dock = System.Windows.Forms.DockStyle.Fill;
            this.txtRes.Location = new System.Drawing.Point(0, 0);
            this.txtRes.Multiline = true;
            this.txtRes.Name = "txtRes";
            this.txtRes.ReadOnly = true;
            this.txtRes.Size = new System.Drawing.Size(1258, 100);
            this.txtRes.TabIndex = 0;
            // 
            // 打开标识ToolStripMenuItem
            // 
            this.打开标识ToolStripMenuItem.Name = "打开标识ToolStripMenuItem";
            this.打开标识ToolStripMenuItem.Size = new System.Drawing.Size(270, 34);
            this.打开标识ToolStripMenuItem.Text = "打开标识";
            // 
            // Main
            // 
            this.AutoScaleDimensions = new System.Drawing.SizeF(9F, 18F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
            this.ClientSize = new System.Drawing.Size(1258, 744);
            this.Controls.Add(this.txtPanel);
            this.Controls.Add(this.webMain);
            this.Controls.Add(this.toolStrip);
            this.Icon = ((System.Drawing.Icon)(resources.GetObject("$this.Icon")));
            this.Margin = new System.Windows.Forms.Padding(4);
            this.MinimumSize = new System.Drawing.Size(1280, 800);
            this.Name = "Main";
            this.Text = "GameWeb";
            this.Load += new System.EventHandler(this.Main_Load);
            this.toolStrip.ResumeLayout(false);
            this.toolStrip.PerformLayout();
            ((System.ComponentModel.ISupportInitialize)(this.webMain)).EndInit();
            this.txtPanel.ResumeLayout(false);
            this.txtPanel.PerformLayout();
            ((System.ComponentModel.ISupportInitialize)(this.btnHide)).EndInit();
            this.ResumeLayout(false);
            this.PerformLayout();

        }

        #endregion
        private System.Windows.Forms.ToolStrip toolStrip;
        private ToolStripSpringTextBox txtUrl;
        private System.Windows.Forms.ToolStripButton btnGo;
        private System.Windows.Forms.ToolStripLabel toolStripLabel1;
        private System.Windows.Forms.ToolStripDropDownButton toolStripDropDownButton1;
        private System.Windows.Forms.ToolStripMenuItem 打开调试ToolStripMenuItem;
        private System.Windows.Forms.ToolStripMenuItem web调试ToolStripMenuItem;
        private System.Windows.Forms.ToolStripMenuItem 本地注入ToolStripMenuItem;
        private System.Windows.Forms.ToolStripSeparator toolStripSeparator2;
        private Microsoft.Web.WebView2.WinForms.WebView2 webMain;
        private System.Windows.Forms.Panel txtPanel;
        private System.Windows.Forms.TextBox txtRes;
        private System.Windows.Forms.PictureBox btnHide;
        private System.Windows.Forms.ToolStripMenuItem 新建标识ToolStripMenuItem;
        private System.Windows.Forms.ToolStripMenuItem 打开标识ToolStripMenuItem;
    }
}

