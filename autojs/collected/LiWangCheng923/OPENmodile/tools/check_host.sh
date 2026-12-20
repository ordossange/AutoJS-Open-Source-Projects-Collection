#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
tmp="$(mktemp -d)"
trap 'rm -rf "$tmp"' EXIT
compiler=(javac)
if ! command -v javac >/dev/null; then compiler=(java -m jdk.compiler/com.sun.tools.javac.Main); fi
"${compiler[@]}" -encoding UTF-8 -d "$tmp" \
  app/src/main/java/org/openmobile/agent/{ToolStream,SendGate,SpeechChunks,FunctionToolGate,SemanticMatcher,RecoveryEngine,AgentOrchestrator,SafetyPolicy,StateObserver,ResultVerifier,DeviceIntent,ContactNameMatcher,DynamicUiPolicy,VisualCapturePolicy,RobotMotion,CrossAppSession,ReplyIntent,ReplyRoutePolicy,ReplyEvidence,ReplyNavigationPolicy,ReplyTaskTrace,ReplyPathPolicy,ContextIntent,NotificationReplyPolicy,ComposerSendPolicy,SpokenMessage,NativeMessageSkill,SharedStoragePolicy,SemanticTaskGate,DynamicExecutionState,GoalLedger,PlanningRetryBudget,SearchLocator}.java \
  tools/host-tests/{ToolStreamHostTest,SendGateHostTest,VoiceToolsHostTest,AgentRecoveryHostTest,OrchestratorHostTest,DeviceIntentHostTest,ContactNameMatcherHostTest,DynamicUiPolicyHostTest,VisualRobotHostTest,CrossAppSessionHostTest,AutonomousReplyHostTest,ReplyStabilityHostTest,ContextIntentHostTest,NotificationReplyHostTest,ComposerSendHostTest,SpokenMessageHostTest,NativeMessageSkillHostTest,SharedStoragePolicyHostTest,SemanticTaskGateHostTest,DynamicExecutionStateHostTest,GoalLedgerHostTest,PlanningRecoveryHostTest,SearchLocatorHostTest}.java
for test in ToolStreamHostTest SendGateHostTest VoiceToolsHostTest AgentRecoveryHostTest OrchestratorHostTest DeviceIntentHostTest ContactNameMatcherHostTest DynamicUiPolicyHostTest VisualRobotHostTest CrossAppSessionHostTest AutonomousReplyHostTest ReplyStabilityHostTest ContextIntentHostTest NotificationReplyHostTest ComposerSendHostTest SpokenMessageHostTest NativeMessageSkillHostTest SharedStoragePolicyHostTest SemanticTaskGateHostTest DynamicExecutionStateHostTest GoalLedgerHostTest PlanningRecoveryHostTest SearchLocatorHostTest; do
  java -cp "$tmp" "org.openmobile.agent.$test"
done
