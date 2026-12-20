<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-three-probe-debugger-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>VS Code, JetBrains IDE などの DAP クライアントからスクリプトをデバッグ, ブレークポイント, ステップ実行, コールスタックと変数の表示に対応</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 言語 (Languages)

******

現在の README.md は次の言語に対応しています:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-es.md)
- 日本語 [ja] # 現在
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ar.md)

******

### 概要

******

3-Probe Debugger は AutoJs6 のリモートデバッグ用プラグインです. 端末上で Debug Adapter Protocol (DAP) サーバーを動かし, VS Code, JetBrains IDE, Neovim など DAP に対応したエディターから端末上の AutoJs6 スクリプトを直接デバッグできるようにします: ブレークポイントの設定, ステップ実行, コールスタックと変数の確認, デバッグコンソールでの式の評価. Rhino JavaScript, TypeScript (Source Map により元のソース上でブレークポイントを設定) と Node.js のスクリプトに対応します.

DAP サーバーはプラグイン自身のプロセスで動き, AutoJs6 ホストのデバッグコアを通じてスクリプトの実行を制御します. そのためどの DAP クライアントからも接続でき, 特定のエディターに縛られません. AutoJs6 VSCode 拡張機能 1.3.0 以降ではパソコンで F5 を押すだけでデバッグを始められます. その他のクライアントは ADB のポート転送で端末上の DAP ポート 8347 に接続します. Node.js スクリプトには, エディター付属の Node デバッガーがこのプラグインの Inspector 中継 (ポート 8348) を通じてアタッチします.

> AutoJs6 6.8.1 (6641) 以降が必要です. Node.js スクリプトのデバッグには Node.js ランタイムプラグイン 2.2.0 以降, VS Code でのデバッグには AutoJs6 VSCode 拡張機能 1.3.0 以降も必要です. 詳しい使い方はプロジェクトドキュメントの [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts) と [3-Probe Debugger](https://supermonster003.github.io/AutoJs6-Documentation/#/threeProbeDebugger) を参照してください.

******

### 機能ハイライト

******

- ブレークポイント: 行ブレークポイント, `debugger` 文, 条件付きブレークポイント, ヒットカウントブレークポイント, ログポイント, 例外ブレークポイント (すべて / 未捕捉). スクリプトの読み込み前に設定したブレークポイントは, 読み込み後に停止できる行へ自動で補正されます.
- データブレークポイント (1.1.0 以降): スクリプトの一時停止中に変数ビューでオブジェクトのプロパティ, 配列の要素, 変数 (ローカル, クロージャ, グローバル) を選ぶと, それが書き込まれたときに書き込んだ文の次の文で一時停止し, 新しい値と書き込んだ行を表示します. 条件では書き込まれた値を `$newValue` で参照でき, ヒットカウントは書き込みの回数で数え, スクリプトごとに最大 32 個. 書き込み時のみ一時停止し, Rhino で動くスクリプトのみが対象で, デバッグ終了後は残りません.
- 実行制御: 続行, 一時停止, ステップオーバー / ステップイン / ステップアウト, セッションの再起動. 1 つのスレッドが止まると, 既定では同じスクリプトの他のスレッドも一緒に一時停止します. ヒットしたスレッドだけを止めることもできます.
- コールスタックと変数: 全スレッドのコールスタック (`threads.start` のスレッド, タイマー, UI コールバックを含む), ローカル / クロージャ / グローバルスコープの変数ツリー. Java オブジェクトは展開でき, 変数の値も変更できます.
- 評価: ウォッチ式, ホバーでの評価, 補完付きのデバッグコンソール. スクリプトのコンソール出力はエディターにも表示されます.
- 3 つの開始方法: パソコンからスクリプトを起動してデバッグする, 実行中のスクリプトにアタッチする, スクリプトの起動後にデバッガーのアタッチを待たせる (アプリ内の "デバッグ実行" とスクリプトモジュール `debugging`).
- TypeScript と Node.js: TypeScript スクリプト (TypeScript Engine プラグインが必要) はソースマップにより元のソースでブレークポイントとステップ実行ができます. Node.js スクリプト (Node.js ランタイムプラグイン 2.2.0 以降が必要) はデバッグモードで起動して最初の行で待ち, エディター付属の Node デバッガーがアタッチします.
- 子スクリプト: `engines.execScript` で起動した子スクリプトは既定で同じセッションに入ります. 子セッションに対応したクライアント (VS Code など) では, 子スクリプトごとに独立したセッションにもできます.
- クライアント: AutoJs6 VSCode 拡張機能ではワンステップでデバッグでき, ポートの照会と ADB 転送を自動で行います. JetBrains IDE は LSP4IJ の汎用 DAP 構成でアタッチでき, Neovim (nvim-dap) などの汎用クライアントはアドレスとポートを指定してアタッチします.
- スマートフォン側: プラグインのホーム画面に, デバッグサービスが動作中か, 接続方法 (アドレス, LAN アドレスの QR コード, adb forward コマンド), 開いているセッションと一時停止中のスレッド, 確認待ちのペアリング要求を表示します. システムがバックグラウンド動作を制限しているときは注意と動作を続けるための説明を表示します. スクリプトの一時停止中は "再開" ボタン付きの通知を表示し, 設定ではポート, 待ち受け範囲, トークンモード, ペアリング済みのコンピューター, 外観を変更できます.
- 接続とペアリング: ADB 転送, LAN 直接接続, AutoJs6 の開発接続のいずれでもデバッグできます. LAN のパソコンが初めて接続すると, スマートフォンが通知 (画面オフ時は全画面) で "許可して記憶 / 今回のみ / 拒否" を尋ねます. 許可して記憶したパソコンはペアリングキーで識別され, アドレスが変わっても再び尋ねられません. 無人のテスト機ではトークンモードも使えます.

******

### 使用方法

******

1. [Releases](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/releases) から APK をダウンロードしてインストールします. パッケージはすべての ABI 共通の 1 つです.
2. AutoJs6 を内部バージョン 6641 (6.8.1) 以降に更新し, プラグインセンターでこのプラグインを有効にしてから (既定では無効), AutoJs6 のドロワーでデバッグサービスをオンにします.
3. パソコンで AutoJs6 VSCode 拡張機能から端末に接続し, F5 で現在のスクリプトをデバッグします. 他の DAP クライアントを使う場合は, 先に `adb forward tcp:8347 tcp:8347` を実行し, クライアントを `127.0.0.1:8347` にアタッチします.

> プラグインは Android 7.0 (API 24) 以降の端末に対応しています. 唯一のネイティブライブラリは Jetpack Compose のもので, 16 KB メモリページに揃えられているため, パッケージはすべての ABI 共通の 1 つです. AutoJs6 でパッケージ化したアプリはデバッグできません.

******

### デバッグクライアントの接続

******

VS Code (AutoJs6 VSCode 拡張機能 1.3.0 以降) ではデバッガーの種類 `autojs6` を使います. launch.json がなければ F5 で現在のファイルを直接デバッグします:

```jsonc
// .vscode/launch.json (AutoJs6 VSCode extension 1.3.0 or later)
{
    "version": "0.2.0",
    "configurations": [
        { "type": "autojs6", "request": "launch", "name": "Debug current script", "program": "${file}", "stopOnEntry": false },
        { "type": "autojs6", "request": "attach", "name": "Attach to a running script", "waitForTarget": true }
    ]
}
```

汎用 DAP クライアントは先に ADB でポートを転送し, ローカルアドレスにアタッチします. たとえば Neovim (nvim-dap) では次のとおりです:

```lua
-- adb forward tcp:8347 tcp:8347
local dap = require("dap")
dap.adapters.autojs6 = { type = "server", host = "127.0.0.1", port = 8347 }
dap.configurations.javascript = {
    { type = "autojs6", request = "attach", name = "AutoJs6: attach", waitForTarget = true },
}
```

- `launch` は端末上でスクリプトをデバッグモードで実行します. よく使う属性は `program`, `stopOnEntry`, `localRoot` / `remoteRoot` です. `attach` は実行中のスクリプトにアタッチし, `targetId` / `targetName` で対象を選び, `waitForTarget` で次に起動するスクリプトを待ちます.
- `justMyCode` (既定 `true`) はステップ実行で AutoJs6 の組み込みモジュールに入らないようにします. `stopAllThreads` (既定 `true`) はブレークポイントのヒット時に全スレッドを止めるかどうかを決めます. `uiThreadPauseTimeoutMs` (既定 `60000`, `0` で自動再開なし) は UI スレッドの一時停止時間を制限します.
- 汎用 DAP クライアントは `host` と `port` でアドレスを指定し, VSCode 拡張機能の自動セットアップを省きます. DAP ポート 8347 は既定で端末のループバックアドレスだけで待ち受けるため, 先に ADB で転送してください.
- Node.js スクリプトはエディター付属の Node デバッガー (VS Code の js-debug, WebStorm) が Inspector 中継ポート 8348 を通じてデバッグします. 汎用 DAP クライアントでは各自の構成が必要です.

******

### よくある質問

******

#### VS Code は必須ですか?

いいえ. プラグインは標準の Debug Adapter Protocol を実装しているので, VS Code, JetBrains IDE (LSP4IJ 経由), Neovim (nvim-dap) などの DAP クライアントから接続できます. VSCode 拡張機能はワンステップでのデバッグと自動ポート転送を追加で提供します.

#### AutoJs6 でパッケージ化したアプリはデバッグできますか?

できません. パッケージ化したアプリにはデバッグコアの外部入口がないため, どんな場合もアタッチできません.

#### デバッグサービスをオンにするとスクリプトは遅くなりますか?

デバッグサービスがオンの間に起動した Rhino スクリプトにはデバッグフックが入り, 純粋な JavaScript の計算は約 25% - 57% 遅くなりますが, 自動化 API を呼ぶスクリプトへの影響はわずかです (実測値はプロジェクトドキュメントの [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts)). デバッグサービスをオフにすると, 新しく起動するスクリプトに余分な負荷はありません.

#### UI スレッドで一時停止するとアプリが応答しなくなりますか?

UI コールバック内での一時停止は可能で, パソコンと端末の通知の両方にメインスレッドが一時停止中であることが表示されます. 既定では 60 秒後に自動で再開し, 起動構成の `uiThreadPauseTimeoutMs` で変更またはオフにできます.

#### データブレークポイントを設定できない変数と, 無効になる場合は?

getter / setter プロパティ (代わりに setter の中にブレークポイントを設定), Java で実装された組み込みプロパティ (配列の `length` など), 定数と読み取り専用プロパティ, Java オブジェクト, 型付き配列, Map / Set のエントリ, Proxy は監視できず, VS Code はこれらに "Break on Value Change" を表示しません. ローカル変数の関数が戻ったとき (その関数が入れ子の関数を定義している場合を除く), プロパティが削除されるか getter / setter に変わったとき, 配列が短くなったときやオブジェクトが回収されたときにデータブレークポイントは無効になります. VS Code はそれをグレー表示せず, ブレークポイントビューのその行にポインターを置くと説明が表示されます. 詳しくはプロジェクトドキュメントの [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts?id=数据断点).

#### スマートフォンにペアリングの確認が表示されない?

確認は通知で表示され, 画面がオフのときは画面をオンにして全画面で表示します. 通知の権限がない (Android 13 以降はプラグインに通知の送信を許可する必要があります) 場合や, システムが通知をポップアップしない (MIUI / HyperOS は新しいアプリのフローティング通知を既定でオフにします) 場合は, プラグインのホーム画面を開いて回答できます. 90 秒以内に答えないと拒否扱いになり, 同じアドレスが 3 回続けて失敗すると一時的に拒否されます.

#### AutoJs6 がシステムに終了されたあと, デバッグサービスが戻らない?

画面がロックされていなければ, AutoJs6 が再び起動してから数秒でデバッグサービスが戻ります. AutoJs6 がロック画面の裏やバックグラウンド (スケジュールタスクなど) で起動した場合は, 次に AutoJs6 のメイン画面を開いたときに戻ります. システムに終了されにくくするには, プラグインのホーム画面の "動作を続けるには" の欄に従ってバッテリーと自動起動を設定してください.

#### Node.js のデバッガーが中継に接続できない?

Node.js のデバッガーは HTTP で中継ポート 8348 にアクセスします. パソコンに HTTP プロキシが設定されている (環境変数 `HTTP_PROXY` など) と, LAN 宛ての要求がプロキシに止められて 503 が返ることがあります. その場合はスマートフォンのアドレスをプロキシを使わない一覧 (`NO_PROXY` など) に加えてください. AutoJs6 VSCode 拡張機能 1.3.0 はローカルのパイプで中継に接続するため影響を受けません.

******

### 権限とセキュリティ

******

プラグインは必要な権限をできるだけ少なくしています:

- 保護された入口: デバッグサービスと起動用の入口は AutoJs6 のプラグイン権限 (`org.autojs.permission.PLUGIN`) で保護されており, 他のアプリから直接呼び出すことはできません. プラグインはプラグインセンターで既定では無効です.
- 待ち受け範囲: DAP ポートは既定でデバイスのループバックアドレスだけで待ち受け, ADB 転送経由でのみ到達できます. プラグインで LAN の待ち受けを手動でオンにすると, 新しいパソコンは初回にスマートフォンでの確認が必要になり, "許可して記憶" したパソコンはペアリングキーで識別されます (スマートフォンにはキーのダイジェストだけを保存). ペアリング済みのパソコンはいつでも取り消せます. Node.js 中継はスマートフォン自身と許可済みのパソコンだけを受け入れます.
- トークンモード: 既定でオフの "トークンのみ検証" モードは無人のテスト端末向けです. トークンは 256 ビットの乱数で定数時間で比較され, 連続した失敗にはレート制限がかかります.
- ログ: 評価した式, 変数の値, スクリプトのソース, トークン, ペアリングキーは通常のログに書き込みません.

******

### アーキテクチャ

******

デバッグは AutoJs6 ホストとこのプラグインが分担して行います:

- ホストのデバッグコア: AutoJs6 6.8.1 以降に組み込まれたデバッグコアが, ブレークポイント, スレッドの一時停止, コールスタック, 変数を管理し, 署名権限で保護された Binder 契約 `debug-adapter-api` を通じてデバッグプロキシをプラグインに渡します. ホストのエディター内デバッガーとリモートデバッグはこのコアを共有します.
- プラグイン: 独立したプロセス `:debug_adapter` のフォアグラウンドサービスで DAP ポートを待ち受け, DAP リクエストをデバッグプロキシの呼び出しに変換し, ペアリング, トークン検証, Node.js Inspector の中継を担当します.
- 接続経路: 標準の DAP ポートに加えて, DAP メッセージを AutoJs6 の開発接続 (ポート 6347 / 7347) に包んで転送することもできるため, VSCode 拡張機能はポート転送なしでデバッグできます.
- ネイティブライブラリと依存関係: プラグインに含まれるのは Jetpack Compose 由来の `libandroidx.graphics.path.so` だけです. DAP コーデックライブラリの選定はロードマップの付録 F に記録しています.

******

### プラグインインターフェース

******

以下の情報は AutoJs6 ホストとプラグイン開発者向けです. ホストはこれらの識別子でプラグインを検出し, 機能ネゴシエーションを行います:

```text
application id: io.github.supermonster003.autojs6.plugin.three.probe.debugger
plugin id: three-probe-debugger
engine: debug-adapter
variant: default
info service: org.autojs.plugin.INFO (category three-probe-debugger)
capability service: org.autojs.plugin.DEBUG_ADAPTER (category debug-adapter), process :debug_adapter
capability contract: debug-adapter-api, contract version 1 (host docs/dev/debug-adapter-protocol-v1.md)
wake action: org.autojs.plugin.action.WAKE
minimum host build: 6641
default ports: DAP 8347, Node.js Inspector relay 8348 (loopback only by default)
native libraries: libandroidx.graphics.path.so of Jetpack Compose only (arm64-v8a, armeabi-v7a, x86_64, x86; 16 KB aligned); a single APK for every ABI
```

******

### 開発ロードマップ

******

計画, 設計上の決定, 進捗は ROADMAP.md のチェックリストに記録しています. 未チェックの項目は実装されていません.

- [ROADMAP.md を見る](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/ROADMAP.md)

******

### リリース履歴

******

#### v1.1.0

_2026/12/05_

- `機能` データブレークポイント (値が変わったときに一時停止), オブジェクトのプロパティ, 配列の要素, 変数が書き込まれた後にスクリプトを一時停止するためのもの, 条件とヒットカウントを設定可能, Node.js スクリプトは対象外 (入口: エディターの変数ビューの右クリックメニュー, VS Code では "Break on Value Change") (プロジェクトドキュメント > [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts?id=数据断点))
- `修正` 外観が AutoJs6 に従い, システムの言語やナイトモードが AutoJs6 と異なる場合, プラグインの画面を開いたときや画面に戻ったとき, 設定で外観を変更したあとに, 画面が一瞬システムの言語とナイトモードで表示される (黒い画面が一瞬見えるなど) ことがある問題. 設定で外観の変更を確定したあとは, 選択ダイアログが閉じてから画面が更新されるようになり, 更新後の画面にダイアログが 2 秒ほど残らなくなりました
- `修正` LSP4J ベースのエディター (LSP4IJ プラグインを使う JetBrains IDE など) で子スクリプトごとに別のセッションを開くと, 子スクリプトのセッションが "uiThreadPauseTimeoutMs must be an integer" などのエラーで開始できないことがある問題 (こうしたエディターは整数の引数を 60000.0 のような小数で返すため, 整数値の小数を整数として受け付けるようにしました)
- `修正` エディターでステップ実行や続行をした後, スクリプトはすでに再び停止しているのに, エディター (JetBrains IDE など) がときどき実行中のまま表示され, 変数の表示やステップ実行の続行ができなくなる問題
- `修正` 中継ポートを通して Node.js スクリプトをデバッグするとき, デバッガーがスクリプトの一覧を読み取ったのと同じ接続でデバッグを始めると (Java HttpClient や OkHttp など接続を再利用するネットワークライブラリで書かれたデバッガーなど), エディターにデバッガーがアタッチしたことが表示されず, スクリプトの終了後もデバッガーが自分で切断するまでセッションが終わらない問題
- `修正` プラグインの外観とシステムの明暗が異なる場合 (例: システムはライト, プラグインは AutoJs6 に従ってダーク), コールドスタートの起動画面がまずシステムの明暗で表示され, 開いた後にプラグインの外観へ切り替わっていました. 現在は外観をシステムにも伝えるため, Android 12 以降ではインストール後 2 回目の起動から起動画面が最初からプラグインの外観になります (Android 11 以前の起動画面は引き続きシステムの明暗に従います). AutoJs6 のナイトモードがシステムに従う設定の場合, システムの明暗を切り替えた後は起動画面もそれに合わせて変わり, 切り替え前の明暗のまま表示されることはありません
- `改善` リリース履歴のページをバージョンごとに展開, 折りたたみできるようにしました. 折りたたむと日付と分類ごとの項目数を表示し, 展開すると分類名を一度だけ示してその下に項目を並べます. すべてまとめて展開, 折りたたみもでき, 開いたときは最新バージョンが展開されます. ページのタイトルは "バージョン履歴" から "リリース履歴" に変わり, サブタイトルにプラグイン名を表示します. 設定の "アプリについて" と更新ダイアログにある入口の名前も同じく変わりました
- `改善` リリース履歴のページにあるリンクを, 元の書式のままではなく, タップするとブラウザで開くリンク文字として表示するようにしました
- `改善` Node.js スクリプトがデバッガーを待つ時間をエディターから指定できるようにしました (起動引数 waitForFrontendTimeoutMs, 最長 10 分, 指定しないときは従来どおり 30 秒). 例えば JavaScript デバッガーのない JetBrains IDE でデバッグするときは, Chrome でアタッチするまでに 2 分の余裕があります (この引数に対応した AutoJs6 6.8.1 以降が必要, それ以外では 30 秒のまま)

#### v1.0.0

_2026/12/05_

- `ヒント` AutoJs6 6.8.1 (6641) 以降が必要です
- `ヒント` プラグインはプラグインセンターで既定では無効です. 有効にしたあと AutoJs6 のホーム画面のドロワーで "デバッグサービス" をオンにすると, パソコンのエディターから接続できます. VS Code でのデバッグには AutoJs6 VSCode 拡張機能 1.3.0 以降が必要です
- `機能` デバッグアダプター (DAP) サービス, VS Code, JetBrains IDE, Neovim などのエディターからデバイス上の AutoJs6 スクリプトをデバッグするためのもの (プロジェクトドキュメント > [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts)) _[`issue #62`](https://github.com/SuperMonster003/AutoJs6/issues/62)_
- `機能` ブレークポイント (条件付き, ヒットカウント, ログポイント, 例外ブレークポイント), ステップ実行, 一時停止, コールスタック, 変数の表示と変更, ウォッチ, ホバー評価, 補完付きのデバッグコンソール
- `機能` 3 通りの開始方法: パソコンからスクリプトを起動してデバッグ, 実行中のスクリプトにアタッチ, または "デバッグ実行" や debugging.waitForAttach でデバッガーを待っているスクリプトにアタッチ
- `機能` TypeScript スクリプトはソースマップにより .ts ソース上でブレークポイントとステップ実行が可能 (TypeScript Engine プラグインが必要. スクリプトで debugging モジュールを使うには 0.7.1 以降が必要)
- `機能` Node.js スクリプトのデバッグ: プラグインが中継ポート (既定 8348) を通してエディター付属の Node.js デバッガーをデバッグモードで起動したスクリプトにつなぎ, スクリプトは最初の行でデバッガーを待ちます (Node.js ランタイムプラグイン 2.2.0 以降が必要)
- `機能` 子スクリプトのデバッグ: engines.execScript などで起動した子スクリプトは既定で同じデバッグセッションに加わります. 子セッションに対応したエディター (VS Code など) では子スクリプトごとに別のセッションも開けます
- `機能` パソコンのファイルとスマートフォン上のスクリプトはデバッグ構成の localRoot/remoteRoot で対応付けられ, ブレークポイント, コールスタック, 出力位置はパソコンのファイルを指します. ローカルファイルのない組み込みモジュールはエディターで読み取り専用で表示できます
- `機能` 3 通りの接続方法: adb forward でスマートフォンのループバックポート (既定 8347) に接続, LAN で直接接続, または AutoJs6 の開発接続 (VS Code 拡張機能がスマートフォンに接続済みなら, ポート転送も追加の確認も不要)
- `機能` LAN 接続のペアリング: パソコンが初めて接続するとスマートフォンが "許可して記憶", "今回のみ", "拒否" を尋ねます (90 秒以内に答えないと拒否扱い). 許可して記憶したパソコンはペアリングキーで接続し, アドレスが変わっても再び尋ねられません
- `機能` ペアリングの確認は通知で表示され, 画面がオフのときは画面をオンにして全画面で表示します (ロック中は許可する前にロック解除が必要). 通知が表示されないときはプラグインのホーム画面でも回答できます
- `機能` 待ち受け範囲を LAN に切り替えるときに通知がオンか確認し, オフなら通知の許可または通知設定を開く入口を表示します
- `機能` 無人のテスト機向けのトークンモード: スマートフォンでは尋ねず, 正しいトークンを含むデバッグ構成だけがデバッグできます. 同じアドレスが 3 回続けて失敗すると一時的に拒否されます (30 秒から最長 15 分)
- `機能` 既定ではスマートフォンのループバックアドレス (127.0.0.1) だけで待ち受けます. Node.js 中継はスマートフォン自身と許可済みのパソコンだけを受け入れます. プラグインのログにはトークン, ペアリングキー, 評価した式を記録しません
- `機能` プラグインのホーム画面に, デバッグサービスが動作中か (止まっているときの対処), 接続方法 (ループバックアドレス, LAN アドレスとその QR コード, adb forward コマンド, エディターごとの説明), 開いているセッションと一時停止中のスレッドを表示
- `機能` "ペアリング済みのコンピューター" ページ (取り消し可能) と設定ページ (ポート, 待ち受け範囲, トークンモード, 外観), 発行履歴と更新確認. AutoJs6 のドロワーにあるデバッグサービスの "設定" ボタンからこの設定を直接開けます
- `機能` スクリプトが一時停止すると "ファイル:行 で一時停止しました" の通知を "再開" ボタン付きで表示します. UI スレッドの一時停止中は自動再開までのカウントダウンを表示します
- `機能` システムがプラグインのバックグラウンド動作を制限しているとき (HyperOS が新しくインストールしたアプリに既定で行うなど), ホーム画面に注意と "アプリ情報" への入口を表示し, "動作を続けるには" の欄で HyperOS, ColorOS などのバッテリーと自動起動の設定を説明します
- `機能` ランチャーアイコンはアダプティブ アイコン (自動/ライト/ダーク) と透明背景のアイコンから選べます (入口: 設定 > ランチャーアイコン)
- `機能` 画面, プラグインセンターの説明, 更新履歴は 10 言語に対応
- `機能` すべての ABI で 1 つの APK を共用し, 16 KB メモリページのデバイスに対応
- `依存関係` Jetpack Compose BOM 2026.09.00 を追加 (プラグインの画面)
- `依存関係` Activity Compose 1.13.0 を追加
- `依存関係` AndroidX Core KTX 1.18.0 を追加
- `依存関係` Kotlin Serialization JSON 1.11.0 を追加 (DAP メッセージのコーデック)
- `依存関係` Navigation Compose 2.10.2 を追加 (プラグインの画面間の移動)
- `依存関係` MaterialKolor Material Color Utilities 4.1.1 を追加 (テーマカラー)
- `依存関係` ZXing Core 3.5.4 を追加 (LAN アドレスの QR コード)

##### その他のリリース履歴は以下を参照

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/assets/doc/CHANGELOG-ja.md)

******

### ビルド

******

この節はソースからプラグインをビルドしたい開発者向けです.

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
.\gradlew.bat :app:appendDigestToReleasedFiles
py .python\generate_markdown.py --check
py .python\generate_icon_studio.py --check
py .python\generate_third_party_notices.py --check
py .python\check_repository.py
```

******

### ライセンス

******

プロジェクトのコードは [Mozilla Public License 2.0](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/LICENSE) で公開されています. サードパーティのコンポーネントとデータについてはサードパーティ通知を参照してください.

- [サードパーティの表示 (THIRD_PARTY_NOTICES.md)](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/THIRD_PARTY_NOTICES.md)

******

### 関連リンク

******

- AutoJs6 プロジェクト: https://github.com/SuperMonster003/AutoJs6
- AutoJs6 VSCode 拡張機能: https://github.com/SuperMonster003/AutoJs6-VSCode-Extension
