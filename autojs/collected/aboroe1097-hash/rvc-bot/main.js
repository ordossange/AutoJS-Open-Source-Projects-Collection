"ui";

const { Logger } = require('./lib/Logger');
const { Config } = require('./lib/Config');
const { BotService } = require('./engine/BotService');

let bot = null;

function createMainUI() {
  ui.layout(
    <vertical padding="16" bg="#0f172a">
      <text text="RVC Bot" textSize="24" textColor="#f8fafc" gravity="center" margin="0 0 0 8" />
      <text text="Rise of Castles Automation Engine" textSize="12" textColor="#94a3b8" gravity="center" margin="0 0 16 0" />

      <horizontal gravity="center" margin="0 0 16 0">
        <button id="startBtn" text="START" textColor="#fff" bg="#10b981" padding="12 8" w="120" />
        <button id="stopBtn" text="STOP" textColor="#fff" bg="#ef4444" padding="12 8" w="120" />
        <button id="settingsBtn" text="Settings" textColor="#f8fafc" bg="#334155" padding="12 8" w="80" />
      </horizontal>

      <card bg="#1e293b" padding="12" margin="0 0 8 0">
        <horizontal>
          <text text="Status:" textColor="#94a3b8" textSize="13" />
          <text id="statusText" text="Idle" textColor="#facc15" textSize="13" margin="4 0 0 0" />
        </horizontal>
        <horizontal>
          <text text="Account:" textColor="#94a3b8" textSize="13" />
          <text id="accountText" text="-" textColor="#60a5fa" textSize="13" margin="4 0 0 0" />
        </horizontal>
        <horizontal>
          <text text="Task:" textColor="#94a3b8" textSize="13" />
          <text id="taskText" text="-" textColor="#a78bfa" textSize="13" margin="4 0 0 0" />
        </horizontal>
      </card>

      <text text="Log" textColor="#94a3b8" textSize="11" margin="0 0 4 0" />
      <scroll w="*" h="280" bg="#0b0f19" padding="8" id="logScroll">
        <vertical id="logContainer" />
      </scroll>
    </vertical>
  );

  ui.startBtn.on('click', () => {
    if (!bot) {
      bot = new BotService();
      bot.onStatus = (status, account, task) => {
        ui.statusText.setText(status);
        ui.accountText.setText(account || '-');
        ui.taskText.setText(task || '-');
      };
    }
    bot.start();
    ui.startBtn.setEnabled(false);
  });

  ui.stopBtn.on('click', () => {
    if (bot) bot.stop();
    ui.startBtn.setEnabled(true);
    ui.statusText.setText('Idle');
    ui.accountText.setText('-');
    ui.taskText.setText('-');
  });

  ui.settingsBtn.on('click', () => {
    const { MainUI } = require('./ui/MainUI');
    MainUI.show();
  });

  Logger.onLog = (line) => {
    ui.logContainer.addView(
      ui.inflate(<text text={line} textSize="10" textColor="#94a3b8" />)
    );
    ui.logScroll.scrollTo(0, ui.logContainer.getHeight());
  };
}

module.exports = {
  start() {
    Logger.info('RVC Bot starting...');
    Config.load();
    createMainUI();
    ui.run();
  }
};
