#!/usr/bin/env python3
"""Source wiring checks, not Android compilation or real-device tests."""
from pathlib import Path
import re
import xml.etree.ElementTree as ET
root = Path(__file__).resolve().parents[1]
main = root / "app/src/main"
source = main / "java/org/openmobile/agent"
d = (source / "DeviceService.kt").read_text()
ui = (source / "MainActivity.kt").read_text()
def check(ok, label):
    if not ok: raise AssertionError(label)
    print("PASS", label)

for p in main.rglob("*.xml"):
    ET.parse(p)
check(True, "Android XML files parse")
token = re.compile(r'/\*[\s\S]*?\*/|//[^\n]*|"""[\s\S]*?"""|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|[{}()\[\]]')
for p in list(root.rglob("*.kt")) + list(root.rglob("*.kts")):
    stack = []
    for m in token.finditer(p.read_text()):
        t = m.group()
        if t in ("{","(","["): stack.append(t)
        elif t in ("}",")","]"):
            assert stack and stack.pop() == {"}":"{",")":"(","]":"["}[t], (p,t)
    assert not stack, p
check(True, "Kotlin and Gradle delimiter balance")
check("ReplyIntent.parse" in (source/"DeviceIntent.java").read_text() and "if (replyIntent != null)" in d and "executeAutonomousReply(replyIntent" in d, "named reply routes into service before generic planning")
check(all(x in d for x in ("ReplyRoutePolicy.resolve","probeReplyContact","ensureReplySearch","replySearchObservation","ensureReplyComposer","ContactNameMatcher.choose")), "actual app and contact navigation wiring")
check(all(x in d for x in ("navigationDecision(","LocalOcr.lines(","ReplyPathStore.remember","replyEvents.receive()")), "semantic/AI/OCR fallbacks and event/cache wiring")
check(all(x in d for x in ("prepareReplyText(","recentReplyContext(","skill.localText?.let","ACTION_SET_TEXT","verifiedDraft(","readyToSend(","ReplyLedger.reserve","ReplyEvidence.verify")), "actual compose, dispatch and result evidence wiring")
check(all(x in d for x in ("generation++","commandJob?.cancel()","replyJob?.cancel()","returnAfterReply(")), "stop and app return wiring")
check("AutonomousReplySettings()" in ui and "ContactDirectory.setReturnMode" in ui and "ContactDirectory.setAllowed" in ui,"user-visible reply settings")
check("versionCode = 37" in (root/"app/build.gradle.kts").read_text(),"versionCode 37")
check("ReplyTaskJournal.step" in d and "ReplyTaskJournal.finish" in d and "ReplyDiagnosticsSettings()" in ui,"persistence and visible task diagnostic wiring")
check("replyModel(" in d and "replyShot(token,false)" in d and "replyShot(token,true)" in d,"model and screenshot counting wiring")
check("ReplyPathPolicy.locator" in d and "ReplyPathPolicy.transition" in d and "ReplyPathStore.invalidate" in d,"history path validation and invalidation wiring")
check("ReplyEvidence.verifyTail" in d and "trace.dispatch(" in d and "ReplyLedger.reserveDetailed" in d,"new-message evidence and single-dispatch journal guard")
check("FLAG_RETRIEVE_INTERACTIVE_WINDOWS" in d and "replyRoot(pkg)" in d,"IME-safe target foreground wiring")
check("ContextIntent.classify" in d and "resolveContextCommand" in d and "SemanticTaskRouter.kind" in (source/"AgentViewModel.kt").read_text(),"contextual command routing across surfaces")
check("observeForTurn" in d and "observedChatTitle" in d and "contextRead=true" in d,"on-demand screen observation with OCR/visual fallback")
check("ContextManager.prompt" in (source/"OverlayConversation.kt").read_text() and "ContextManager.prompt" in (source/"AgentViewModel.kt").read_text(),"shared model conversation and relevance context")
check("ContextManager.begin" in d and "ContextManager.bind" in d and "ContextManager.dispatch" in d and "ContextManager.interrupt" in d,"shared task state and dispatch guard")
check("ContextIntent.canResumeNamed" in d and "ContextManager.recentContact" in d,"safe continuation and contextual recipient resolution")
check("UnifiedContextSettings()" in ui and "ContextManager.clearAll" in ui and "ContextManager.putNote" in ui,"memory controls and preference management")
notification=(source/"MessageNotificationService.kt").read_text()
manifest=ET.parse(main/"AndroidManifest.xml").getroot()
ns="{http://schemas.android.com/apk/res/android}"
listener=next(x for x in manifest.find("application").findall("service") if x.get(ns+"name")==".MessageNotificationService")
check(listener.get(ns+"permission")=="android.permission.BIND_NOTIFICATION_LISTENER_SERVICE","protected notification listener declaration")
check("activeNotifications" in notification and "RemoteInput.addResultsToIntent" in notification and "action.actionIntent.send" in notification,"actual active notification and RemoteInput dispatch wiring")
check("MessageNotificationService.fresh" in d and "tryNotificationDirect" in d and "notificationChatEntry" in d,"live revalidation, notification entry and GUI fallback")
check(d.index("if(tryNotificationDirect(intent,goal,chosenApp")<d.index("var found=notificationChatEntry(chosenApp"),"notification-first route")
check("NotificationReplySettings()" in ui and "ACTION_NOTIFICATION_LISTENER_SETTINGS" in ui,"visible opt-in and permission settings")
check("onNotificationPosted" not in notification and "onNotificationRemoved" not in notification,"no autonomous background read or send callbacks")
check("ComposerSendPolicy.near" in d and "composerPointClear" in d and "submitSemanticSend(selected,token" in d and "submitSemanticSend(pkg,token" in d,"semantic send and verified no-screenshot fallback wired into both send paths")
check("首次启动未进入目标应用，自动重试一次" in d and "getLaunchIntentForPackage" in d,"explicit launch retry")
check("ContextIntent.Kind.SEND_FOLLOWUP" in d and "SpokenMessage.recentNamed" in d and "ReplyIntent.forNamedText" in d,"spoken followup creates new named task")
check("named.withApp(existing.pkg)" in d and 'runCommand("继续",fromOverlay=true' in d,"same-contact app continuity and robot continue button wiring")
check("NativeMessageSkill.plan" in d and "prepareReplyText(skill" in d and "NativeSkillSettings()" in ui,"native message skills wired to actual executor and visible reports")
check("MessageSkillMemory.remember(this,submission.key,submission.method)" in d and d.index("trace.confirmed(ReplyTaskJournal.now());ReplyTaskJournal.update(this,trace)")<d.index("MessageSkillMemory.remember(this,submission.key,submission.method)"),"learn technique only after local verification")
check("LiveTap.UNKNOWN" in d and "fresh()?.clickPath!=null&&click()" in d and "if(result!=LiveTap.REJECTED)return SendSubmission" in d,"no alternate send after accepted/unknown gesture")
check("ContextIntent.Kind.SEND_DRAFT" in d and "NativeMessageSkill.Body.DRAFT&&existingLiteral==null" in d and "原草稿已变化；未填写或发送" in d,"draft-only skill never rewrites cleared or changed draft")
check("recheckPreviousReply(existing" in d and "kind==ContextIntent.Kind.CONTINUE) EnvironmentMemory()" in d,"retry routes independently of foreground")
check("ReplyLedger.reserveTicket" in d and "ContextManager.rejectDispatch" in d and "ReplyLedger.releaseRejected" in d,"definite rejection unlocks own retry reservation")
check("onAccepted={accepted=true}" in d and "accepted||completed" in d,"OCR accepted/cancelled distinction")
check("ContextManager.evidenceHashes" in d and "ContextManager.confirmPrevious" in d and "trace?.rechecked" in d,"read-only prior result verification")
check("resolveSemanticTask(raw,fromOverlay" in d and "replyApi.semanticTool" in d and "SemanticTaskRouter.parse" in d,"validated semantic message tool routed into local execution")
check("getRegionInScreen(region)" in d and "if(replyOcr)" in d and "replyRoot(pkg)" in d,"actual window regions and target root for OCR")
check("Temporary UI focus changed while waiting" in d and "useful<=2||noProgress" in d,"semantic-first dynamic re-observation")
print("Source checks only. Android build and device tests require Android SDK and a device.")
check("GoalFrame.parse(answer.text, nodes.size)" in d and "goals.checkpoint(pkg, groundedLabels" in d and "!goals.complete()" in d,"goal ledger wired into dynamic execution")
check("liveTapResolved { resolveDynamicTap" in d and "dynamicFingerprint(fresh) != state" in d,"screenshot-free revalidated navigation fallback")
check("GoalReview.parse" in d and "reviewEvidence()" in d and "ContextManager.finish(this,token,if(review?.status" in d,"read-only final evidence review")
check("active&&(autonomousReplyActive||replyTarget!=null||dynamicSession!=null)" in d and "setTaskEvents(true, force = true)" in d,"dynamic interactive window acquisition enabled")
check("dynamicEvents.receive()" in d and "waitForDynamicUi(3500L)" in d,"dynamic event-driven verification")
check("execution.stageBoundary()" in d and "Checkpoint next action bypass" in d,"validated checkpoint continuation")
check("retryBudget.permit(e)" in d and "retryBudget.successfulResponse()" in d,"bounded planning network retry")
check(d.index("} else if (localPlan != null && localPlan.all") < d.index("} else if (dynamicOn && target != null)"),"local exact task before dynamic model")
check("dynamicOcr && usableSemanticCount(nodes) > 2" in d and "ocrFrame?.takeIf { screenshotWindow(pkg,token,true)" in d,"weak-semantics OCR and same-window image reuse")
check("continuation = DynamicUiDecision(\"open\",pkg=nextPackage)" in d and "Checkpoint local app transition" in d,"local transition on validated next milestone")
check("SearchLocator.score" in d and "node.hintText" in d and "node.isShowingHintText" in d,"local search uses accessibility hint, semantic IDs and action capabilities")
check("val nodes=collectDynamic(root,true)" in d and "if(reply) 3500" in d,"breadth-first reply search tree budget")
check("SearchLocator.unique(first.second" in d and "val candidate=replyEditor(fresh,pkg)" in d,"ranked ambiguous editor rejection and fresh editor check")
check(d.index('method="本地 OCR"',d.index('private suspend fun ensureReplySearch')) < d.index('if(!acted && modelCalls<4',d.index('private suspend fun ensureReplySearch')),"local OCR before remote planner for search")
check('"search_score"' in d and '"set_text_action"' in d,"generic planner receives local search hints")
