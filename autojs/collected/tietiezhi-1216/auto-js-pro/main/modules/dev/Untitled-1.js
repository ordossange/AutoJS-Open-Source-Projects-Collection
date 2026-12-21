$shell(`ime enable com.netease.nie.yosemite/.ime.ImeService && ime set com.netease.nie.yosemite/.ime.ImeService && am broadcast -a ADB_INPUT_TEXT --es msg ${text}`, true)
