"ui";

const { Config } = require('../lib/Config');
const { Logger } = require('../lib/Logger');

const MainUI = {
  _dialog: null,

  show() {
    const accounts = Config.getAccounts();

    ui.layout(
      <vertical padding="12" bg="#0f172a">
        <text text="Settings" textSize="18" textColor="#f8fafc" gravity="center" margin="0 0 12 0" />

        <tabhost id="tabhost">
          <linear id="tabs" orientation="horizontal" w="*" gravity="center" />
          <frame id="contents" w="*" h="*">
            <scroll id="accountsTab" visibility="gone">
              <vertical id="accountsContainer" padding="4" />
            </scroll>
            <scroll id="tasksTab" visibility="gone">
              <vertical id="tasksContainer" padding="4" />
            </scroll>
            <scroll id="aboutTab" visibility="gone">
              <vertical padding="4">
                <text text="RVC Bot v1.0" textSize="14" textColor="#f8fafc" margin="0 0 8 0" />
                <text text="Rise of Castles automation engine\nBuilt with AutoX.js" textSize="12" textColor="#94a3b8" margin="0 0 16 0" />
                <text text="Tasks:" textSize="12" textColor="#60a5fa" margin="0 0 4 0" />
                <text id="taskListText" textSize="11" textColor="#94a3b8" />
              </vertical>
            </scroll>
          </frame>
        </tabhost>

        <horizontal gravity="center" margin="12 0 0 0">
          <button id="closeBtn" text="Close" textColor="#fff" bg="#ef4444" padding="10 6" w="120" />
          <button id="saveBtn" text="Save" textColor="#fff" bg="#10b981" padding="10 6" w="120" margin="8 0 0 0" />
        </horizontal>
      </vertical>
    );

    this._setupTabHost();
    this._renderAccounts(accounts);
    this._renderTaskList();
    this._setupEvents(accounts);

    this._dialog = ui.dialog();
    this._dialog.show();
  },

  _setupTabHost() {
    const tabs = ['Accounts', 'Tasks', 'About'];
    const tabHost = ui.tabhost;
    tabHost.setTabs(tabs);

    tabHost.on('tabchange', (tabIndex) => {
      ui.accountsTab.setVisibility(tabIndex === 0 ? 0 : 8);
      ui.tasksTab.setVisibility(tabIndex === 1 ? 0 : 8);
      ui.aboutTab.setVisibility(tabIndex === 2 ? 0 : 8);
    });
  },

  _renderAccounts(accounts) {
    ui.accountsContainer.removeAllViews();

    if (accounts.length === 0) {
      ui.accountsContainer.addView(ui.inflate(
        <text text="No accounts configured." textColor="#94a3b8" textSize="13" padding="8" />
      ));
      return;
    }

    for (let i = 0; i < accounts.length; i++) {
      const acc = accounts[i];
      const card = ui.inflate(
        <card bg="#1e293b" padding="8" margin="0 0 6 0">
          <horizontal gravity="center_vertical">
            <checkbox id={`acc_en_${i}`} checked={acc.enabled} textColor="#f8fafc" />
            <vertical margin="0 0 0 8">
              <text text={acc.name} textSize="13" textColor="#f8fafc" />
              <text text={acc.id} textSize="10" textColor="#64748b" />
            </vertical>
          </horizontal>
        </card>
      );
      ui.accountsContainer.addView(card);
    }
  },

  _renderTaskList() {
    const { taskRegistry } = require('../tasks/registry');
    taskRegistry.loadBuiltInTasks();
    const names = taskRegistry.getNames();
    ui.taskListText.setText(names.join('\n') || 'No tasks registered');
  },

  _setupEvents(accounts) {
    ui.closeBtn.on('click', () => {
      if (this._dialog) this._dialog.dismiss();
    });

    ui.saveBtn.on('click', () => {
      for (let i = 0; i < accounts.length; i++) {
        const cb = ui[`acc_en_${i}`];
        if (cb) accounts[i].enabled = cb.isChecked();
      }
      Config.saveAccounts(accounts);
      Logger.info('Settings saved', 'UI');
      toast('Settings saved');
      if (this._dialog) this._dialog.dismiss();
    });
  }
};

module.exports = { MainUI };
