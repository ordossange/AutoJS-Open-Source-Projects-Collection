# IceWar Auto VN Community

Auditable, clean-room Android UI automation for **Kỷ Nguyên Băng Hà: 3Q** (`com.starlight.sg.oversea.vn`). The community edition uses AutoX.js accessibility, screenshots, and ADB. It does not include game binaries, decompiled game code, memory injection, anti-cheat bypasses, or credentials.

This project is independently maintained by [@kabuto-png](https://github.com/kabuto-png) and is not affiliated with or endorsed by the game publisher.

## Capabilities

- Recurring daily tasks through declarative manifests.
- Alliance rally monitoring and guarded participation.
- Event and reward collection flows with bounded retries.
- Five- and six-march scheduling profiles.
- Vietnamese on-device control UI.
- Foreground-package, purchase, premium-currency, and loop safety guards.

## Requirements

- Node.js 20 or newer for validation and tests.
- Python 3.10 or newer for deployment tooling.
- Android Debug Bridge (`adb`).
- AutoX.js v6 on an authorized Android device or emulator.
- A 1080×2400 portrait game surface by default; see [screen compatibility](docs/screen-compatibility.md).

## Set up

```bash
npm ci
npm run validate
adb devices
python3 autox/tools/deploy.py \
  --adb-path "$(command -v adb)" \
  --serial DEVICE_SERIAL \
  --run
```

The default six-march schedule is `autox/config/cycle.json`. The alternate five-march schedule is `autox/config/cycle-five-march.json`. Review every enabled task and formation assumption before unattended use.

## Project boundaries

- Automation is limited to UI actions available to the account owner.
- Purchase, premium-currency, credential, captcha, anti-cheat, and account-security flows are out of scope.
- Every task must use visible preconditions, bounded actions, and observable success evidence.
- Use may violate the game's terms of service or lead to account penalties. You are responsible for where and how you run it.

See [runtime and deployment](docs/runtime.md), [task manifests](docs/task-manifests.md), and [safety policy](docs/safety.md).

## Community

- [Contribution guide](CONTRIBUTING.md)
- [Governance](GOVERNANCE.md)
- [Support](SUPPORT.md)
- [Security policy](SECURITY.md)
- [Code of Conduct](CODE_OF_CONDUCT.md)

The project lead and final maintainer is **[@kabuto-png](https://github.com/kabuto-png)**. Contributions are accepted through pull requests under the governance policy.

## License

Original source code is available under the [MIT License](LICENSE). Cropped game-interface templates under `autox/resources/templates/` are excluded from the MIT grant; see [THIRD_PARTY_ASSETS.md](THIRD_PARTY_ASSETS.md) and [NOTICE](NOTICE).
