const taskRegistry = {
  _tasks: new Map(),
  _builtInsLoaded: false,

  register(TaskClass) {
    const name = TaskClass.name;
    if (this._tasks.has(name)) {
      console.warn(`Task already registered: ${name}`);
      return;
    }
    this._tasks.set(name, TaskClass);
  },

  get(name) {
    return this._tasks.get(name);
  },

  getAll() {
    return Array.from(this._tasks.values());
  },

  getEnabled(enabledMap) {
    return Array.from(this._tasks.entries())
      .filter(([name]) => enabledMap[name] !== false)
      .map(([_, cls]) => cls);
  },

  getNames() {
    return Array.from(this._tasks.keys());
  },

  loadBuiltInTasks() {
    if (this._builtInsLoaded) return;
    this._builtInsLoaded = true;

    require('./CollectRewards');
    require('./AllianceDonate');
    require('./TrainTroops');
    require('./HealTroops');
    require('./UpgradeBuilding');
    require('./Research');
    require('./GatherResources');
  }
};

module.exports = { taskRegistry };
