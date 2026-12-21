# Auto.js v7 (AutoX.js continuation)

[中文文档](README.md)

## Introduction

This project is a continuation and maintenance project of Auto.js / AutoX.js, a JavaScript runtime and development environment on the Android platform that supports accessibility services. Its development goals are similar to JsBox and Workflow.

This project is obtained from [hyb1996](https://github.com/hyb1996/Auto.js)'s Auto.js and continued, previously named AutoX.js (Auto.js modified version). The current code version is 6.5.8. Later we will introduce how the project itself is developed and run, and more developers are welcome to participate in the maintenance and upgrade of this project.

[Mozilla Public License Version 2.0](https://github.com/hyb1996/NoRootScriptDroid/blob/master/LICENSE.md) adopted by [hyb1996](https://github.com/hyb1996/Auto.js) + **non-commercial use**. For various reasons, this product adopts the [GPL-V2](https://opensource.org/licenses/GPL-2.0) license. Whether other contributors or users of this product, they must use it in accordance with the relevant requirements of MPL-2.0 + non-commercial use and GPL-V2.

## Project Origin & Maintenance History

This project is a continuation and maintenance project of Auto.js. The complete origin chain is as follows:

1. Original author's repository: hyb1996's Auto.js, at https://github.com/hyb1996/Auto.js (the origin of Auto.js, licensed under MPL-2.0 + non-commercial use)
2. Direct source repository: https://github.com/clearw5/Auto.js (source code deleted)
3. Secondary maintenance repository: https://github.com/autox-community/AutoX.git (maintenance stopped in November 2025)
4. Current maintenance repository (this repository): https://github.com/Senguk520/Auto.js-v7.git (current maintenance repository)

## License

This project continues the original **GPL-V2 + MPL-2.0 (non-commercial use)** dual license, unchanged. The existing LICENSE files (`LICENSE.md` and `LICENSE-GPL-V2.md`) continue to be used and require no modification.

About the two licenses:

* GPL-V2 [https://opensource.org/licenses/GPL-2.0](https://opensource.org/license/gpl-2-0/)
* MPL-2 (https://www.mozilla.org/MPL/2.0)

## Features

1. Simple and easy-to-use automation functions implemented by accessibility services
2. Floating window recording and running
3. More professional & powerful selector API, providing search, traversal, information acquisition, operation, etc. on the controls on the screen. Similar to Google's UI testing framework UiAutomator, you can also use it as a mobile UI testing framework
4. Using JavaScript as the scripting language, and supporting functions such as code completion, variable renaming, code formatting, search and replacement, etc., it can be used as a JavaScript IDE
5. Supports the use of e4x to write the interface, and can package JavaScript as an apk file, you can use it to develop small tool applications
6. Supports the use of root privileges to provide more powerful screen tap, swipe, record and run shell commands. Recording can generate js files or binary files, and the playback of recorded actions is relatively smooth
7. Provides functions such as taking screenshots, saving screenshots, finding colors in pictures, and finding pictures
8. Can be used as a Tasker plugin, combined with Tasker for daily workflow
9. With an interface analysis tool, similar to Android Studio's LayoutInspector, it can analyze the interface hierarchy and scope, and obtain the control information on the interface.

## Differences from Button Wizard and similar software

This software is different from software such as Button Wizard. The main differences are:

1. Auto.js is mainly aimed at automation and workflow, and is more convenient for daily life and work, such as automatically blocking notifications when starting a game, one-click WeChat video with a specific contact (this problem has appeared on Zhihu, and it is difficult for the elderly to perform complex operations to make WeChat video with their children), etc.
2. Auto.js has better compatibility. Coordinate-based button sprites and script sprites are prone to resolution problems, while control-based Auto.js does not have this problem.
3. Auto.js does not require root privileges to perform most tasks. Only related functions that require precise coordinate clicks and swipes require root privileges.
4. Auto.js can provide functions such as interface writing, not merely existing as a script software.

## Related Links

### Current maintenance repository

* Open source address: https://github.com/Senguk520/Auto.js-v7.git

### Historical reference

* AutoX.js Docs: http://doc.autoxjs.com/
* Secondary maintenance repository: https://github.com/autox-community/AutoX.git
* Early AutoX.js open source address: https://github.com/kkevsekk1/AutoX (historical reference)
* Direct source repository: https://github.com/clearw5/Auto.js (source code deleted)
* Original author's repository: https://github.com/hyb1996/Auto.js

### Download address

Historical release download address (reference): [https://github.com/kkevsekk1/AutoX/releases](https://github.com/kkevsekk1/AutoX/releases)

#### APK version description
- universal: Universal version (don't care about the size of the installation package, just use this version, including the following 2 CPU architectures so)
- armeabi-v7a: 32-bit ARM device (preferred for spare devices)
- arm64-v8a: 64-bit ARM device (mainstream flagship)

## Auto.js information

* Official Forums: [autojs.org](http://www.autojs.org)
* Docs: Online documentation is [here](https://hyb1996.github.io/AutoJs-Docs/). The documentation is still incomplete at the moment.
* Example: Some examples can be viewed [here](https://github.com/hyb1996/NoRootScriptDroid/tree/master/app/src/main/assets/sample), or viewed and run directly within the app.

## Architecture diagram

To be added, but is anyone really interested in this? Welcome to contact me to communicate.

## About License

##### This product is licensed under the [GPL-V2](https://opensource.org/licenses/GPL-2.0) license

##### For historical reasons, the protocol of the [Auto.js Project](https://github.com/hyb1996/Auto.js) has to be followed:

Based on the [Mozilla Public License Version 2.0](https://github.com/hyb1996/NoRootScriptDroid/blob/master/LICENSE.md)
with the following terms: **Non-Commercial Use** — The source code and binary products of this project and its derived projects may not be used for any commercial or for-profit use.

#### Code contributors need to take note

No one in the original text states that the license is MPL2.0, and the newly added files or modified (only for repairing your own) code adopts GPL-V2, and relevant declarations are required.

``` java
// SPDX-License-Identifier: GPL-2.0
// Claim your copyright
```

#### Others using AutoX.js, please pay attention to in-depth development

* If you use GPL-2.0 declared code or compiled binaries, you need to open source all your code.
* If you only use MPL-2.0 stuff, you need to open source the relevant code you modified.

#### Aside from this product, talking about open source and business

* Open source does not mean free use, and open source does not mean prohibiting commercial use.
* Open source things can be commercialized, but you need to open source according to the regulations.
* Commercial products can be open source, such as Red Hat.
* If you do not use open source products according to the open source agreement, you can look into the source of OpenWrt and the domestic infringement cases in recent years.

#### For js scripts developed by other people running on this, do they need to follow GPL-2.0?

* That is your freedom, not restricted by this agreement, just like Linux running software.

#### Is it possible to use this product or Auto.js product for commercial use?

* Whether this product can be used for commercial use depends on the original Auto.js, because many functions and code are copyrighted by Auto.js.
* Whether Auto.js can be commercialized depends on your understanding of the accompanying "non-commercial use" and its legal effect.
* Anyway, this product will not use Auto.js for commercial use.

## Compilation

Environment requirement: JDK version 17 or above

Command description: Run the command in the project root directory. If using Windows PowerShell < 7.0, use the command containing ";".

##### Install the debug build locally to the device:
```shell
./gradlew app:buildDebugTemplateApp && ./gradlew app:assembleV6Debug && ./gradlew app:installV6Debug
#or
./gradlew app:buildDebugTemplateApp ; ./gradlew app:assembleV6Debug ; ./gradlew app:installV6Debug
```
The generated debug version APK file is under app/build/outputs/apk/v6/debug with the default signature.

##### Compile the release version locally:
```shell
./gradlew app:buildTemplateApp && ./gradlew inrt:cp2APP && ./gradlew app:assembleV6
#or
./gradlew app:buildTemplateApp ; ./gradlew inrt:cp2APP ; ./gradlew app:assembleV6
```
The generated APK file is an unsigned APK file under app/build/outputs/apk/v6/release, and needs to be signed before it can be installed.

##### Local Android Studio to run the debug build to the device:
First run the following command:

```shell
./gradlew app:buildDebugTemplateApp
```

Then click the Android Studio Run button.

##### Local Android Studio compiles and signs the release APK:
First run the following command:

```shell
./gradlew app:buildTemplateApp
```

Then click Android Studio menu "Build" -> "Generate Signed Bundle / APK..." -> check "APK" -> "Next" -> select or create a new certificate -> "Next" -> select "v6Release" -> "Finish".
The generated APK file is under app/v6/release.
