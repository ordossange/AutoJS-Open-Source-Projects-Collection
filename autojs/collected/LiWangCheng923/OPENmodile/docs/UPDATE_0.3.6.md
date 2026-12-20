# 0.3.6-alpha — latency test build

This cumulative native source update includes 0.3.1–0.3.6 changes. Preserve the existing GitHub Actions workflow. Upload the extracted files at the repository root and compile through the established workflow.

| Area | Change | Validation |
|---|---|---|
| Network | Shared OkHttp client | Source only |
| Chat | First delta immediately; later updates coalesced at 32 ms | Source only |
| App switching | Readiness polling at 120 ms; up to 8 seconds for launch and 5 seconds for chat opening | Source only |
| Video | Accessible progress sampled at 300 ms instead of 900 ms | Source only |
| Files | Batched SAF metadata, legacy fallback, cached statistics/sort, SHA-256 retained | Source only |

The above intervals are implementation parameters, not benchmark measurements. The 6-second manual tool preparation interval remains to allow navigation to the intended screen. The 5-second robot fade remains unchanged.

Test on an authorized test account:
- Compare cold and warm model requests, time to first visible text, and completion.
- Test app launch on warm and cold starts and stop during readiness polling.
- Compare reported API and send-path times in reply mode.
- Compare file scan times for the same directory, verify counts and metadata, and verify fallback on another provider.
- Test long streaming replies, stop, history, image attachments, and video behavior.
- Confirm no unexpected recipient or duplicate message.

No APK or performance benchmark was produced in this environment.
