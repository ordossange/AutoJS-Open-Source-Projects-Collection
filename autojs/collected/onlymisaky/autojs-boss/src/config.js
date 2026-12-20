const config = {
  pkg: 'com.hpbr.bosszhipin',
  mainActivity: 'com.hpbr.bosszhipin.module.main.activity.MainActivity',
  detailActivity: 'com.hpbr.bosszhipin.geekjd.activity.BossJobPagerActivity',
  chatActivity: 'com.hpbr.bosszhipin.chat.single.activity.ChatRoomActivity',
  jobTitleMatches: {
    include: ['前端', 'web'],
    exclude: [],
  },
  excludeCompanies: [],
  excludeJobDescriptionKeywords: [],
  salaryRange: [25, 25],
  salaryNotInRangeMsg: '薪资不在范围内',
  msgs: ['您好，我对这份工作非常感兴趣，希望可以有机会与您进一步沟通。'],
  sendBounds: [959, 2235, 1036, 2312],
  whileNotMatchLoadFullJobDescription: false,
  whileNotMatchLoadFullJobDetail: false,
};

/**
 * 格式化字符串数组，过滤空字符串
 * @param {any} stringArrConfig
 * @returns {string[]} stringArray
 */
function formatStringArr(stringArrConfig) {
  if (Array.isArray(stringArrConfig)) {
    return stringArrConfig.reduce((prev, item) => {
      const str = `${item}`.trim();
      if (!['undefined', 'null', ''].includes(str)) {
        prev.push(str);
      }
      return prev;
    }, []);
  }
  return [];
}

function getConfig(configPath) {
  if (!configPath.endsWith('.json')) {
    return {};
  }
  const path = files.join(files.cwd(), configPath);
  const userConfigStr = files.read(path, 'utf-8');
  const config = JSON.parse(userConfigStr);

  return config;
}

function overrideConfig() {
  try {
    const userConfig = getConfig('boss-auto-config.json');

    const jobTitleIncludes = formatStringArr(userConfig?.jobTitleMatches?.include);
    if (jobTitleIncludes.length > 0) {
      config.jobTitleMatches.include = jobTitleIncludes;
    }

    const jobTitleExcludes = formatStringArr(userConfig?.jobTitleMatches?.exclude);
    if (jobTitleExcludes.length > 0) {
      config.jobTitleMatches.exclude = jobTitleExcludes;
    }

    const excludeCompanies = formatStringArr(userConfig?.excludeCompanies);
    if (excludeCompanies.length > 0) {
      config.excludeCompanies = excludeCompanies;
    }

    const excludeJobDescriptionKeywords = formatStringArr(userConfig?.excludeJobDescriptionKeywords);
    if (excludeJobDescriptionKeywords.length > 0) {
      config.excludeJobDescriptionKeywords = excludeJobDescriptionKeywords;
    }

    config.salaryNotInRangeMsg = typeof userConfig?.salaryNotInRangeMsg === 'string'
      ? userConfig?.salaryNotInRangeMsg.trim()
      : config.salaryNotInRangeMsg;

    const salaryRange = userConfig?.salaryRange;
    if (Array.isArray(salaryRange)
      && salaryRange.length === 2
      && salaryRange.every((item) => !Number.isNaN(Number(item)))
      && salaryRange[0] <= salaryRange[1]
    ) {
      config.salaryRange = salaryRange.map((item) => Number(item));
    }

    const msgs = formatStringArr(userConfig?.msgs);
    if (msgs.length > 0) {
      config.msgs = msgs;
    }

    const sendBounds = userConfig?.sendBounds;
    if (Array.isArray(sendBounds)
      && sendBounds.length === 4
      && sendBounds.every((item) => !Number.isNaN(Number(item)))
    ) {
      config.sendBounds = sendBounds.map((item) => Number(item));
    }

    if ('whileNotMatchLoadFullJobDescription' in userConfig) {
      config.whileNotMatchLoadFullJobDescription = !!userConfig.whileNotMatchLoadFullJobDescription;
    }

    if ('whileNotMatchLoadFullJobDetail' in userConfig) {
      config.whileNotMatchLoadFullJobDetail = !!userConfig.whileNotMatchLoadFullJobDetail;
    }

    toast('读取配置成功');
  }
  catch {
    toast('读取配置失败，使用默认配置');
  }
}

function mergeConfig() {
  try {
    const additionalConfig = getConfig('boss-auto-config-2.json');

    const jobTitleIncludes = formatStringArr(additionalConfig?.jobTitleMatches?.include);
    if (jobTitleIncludes.length > 0) {
      config.jobTitleMatches.include.push(...jobTitleIncludes);
    }

    const jobTitleExcludes = formatStringArr(additionalConfig?.jobTitleMatches?.exclude);
    if (jobTitleExcludes.length > 0) {
      config.jobTitleMatches.exclude.push(...jobTitleExcludes);
    }

    const excludeCompanies = formatStringArr(additionalConfig?.excludeCompanies);
    if (excludeCompanies.length > 0) {
      config.excludeCompanies.push(...excludeCompanies);
    }

    const excludeJobDescriptionKeywords = formatStringArr(additionalConfig?.excludeJobDescriptionKeywords);
    if (excludeJobDescriptionKeywords.length > 0) {
      config.excludeJobDescriptionKeywords.push(...excludeJobDescriptionKeywords);
    }

    const msgs = formatStringArr(additionalConfig?.msgs);
    if (msgs.length > 0) {
      config.msgs.push(...msgs);
    }
    toast('附加配置已添加');
  }
  catch { }
}

overrideConfig();
mergeConfig();

export default config;
