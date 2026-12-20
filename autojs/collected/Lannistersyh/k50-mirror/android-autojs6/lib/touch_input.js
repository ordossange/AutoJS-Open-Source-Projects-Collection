/**
 * Real-time touch, swipe, navigation, volume, and text/clipboard injection for AutoJs6.
 * Uses AccessibilityService GestureDescription.StrokeDescription.continueStroke when supported
 * for iPhone-Mirroring-like live dragging, with safe fallback to gesture()/swipe()/Shizuku.
 */
(function (root) {
  var GestureDescription = android.accessibilityservice.GestureDescription;
  var GestureResultCallback = android.accessibilityservice.AccessibilityService.GestureResultCallback;
  var AccessibilityNodeInfo = android.view.accessibility.AccessibilityNodeInfo;
  var Path = android.graphics.Path;
  var Bundle = android.os.Bundle;
  var Build = android.os.Build;
  var Handler = android.os.Handler;
  var Looper = android.os.Looper;
  var Context = android.content.Context;
  var AudioManager = android.media.AudioManager;

  function createTouchInput(caps) {
    var mainHandler = new Handler(Looper.getMainLooper());
    var canContinueStroke = Build.VERSION.SDK_INT >= 26;
    var activeStroke = null;
    var inFlight = false;
    var pointerDown = false;
    var pointerIdSeq = 0;
    var activePointerSeq = 0;
    var downX = 0;
    var downY = 0;
    var downAt = 0;
    var lastDispatchedX = 0;
    var lastDispatchedY = 0;
    var pendingPoints = [];
    var pendingRelease = false;
    var dragTrail = [];

    function getService() {
      return caps.getAccessibilityService();
    }

    function clampCoord(val, maxVal) {
      var n = Math.round(Number(val) || 0);
      if (n < 1) n = 1;
      if (maxVal > 2 && n > maxVal - 1) n = maxVal - 1;
      return n;
    }

    function resolveXY(msg) {
      var devW = Number(msg.devW) || Number(device.width) || 1440;
      var devH = Number(msg.devH) || Number(device.height) || 3200;
      var x = typeof msg.nx === "number" ? msg.nx * devW : Number(msg.x);
      var y = typeof msg.ny === "number" ? msg.ny * devH : Number(msg.y);
      return {
        x: clampCoord(x, devW),
        y: clampCoord(y, devH),
        devW: devW,
        devH: devH
      };
    }

    function resetDragState() {
      activeStroke = null;
      inFlight = false;
      pointerDown = false;
      pendingPoints = [];
      pendingRelease = false;
      dragTrail = [];
    }

    function buildCallback(seq) {
      try {
        return new JavaAdapter(GestureResultCallback, {
          onCompleted: function () {
            if (seq !== activePointerSeq) return;
            inFlight = false;
            flushPendingStroke(seq);
          },
          onCancelled: function () {
            if (seq !== activePointerSeq) return;
            resetDragState();
          }
        });
      } catch (e) {
        canContinueStroke = false;
        return null;
      }
    }

    function flushPendingStroke(seq) {
      if (seq !== activePointerSeq || inFlight || !activeStroke) return;
      var service = getService();
      if (!service) {
        resetDragState();
        return;
      }

      if (pendingPoints.length === 0 && !pendingRelease) {
        return;
      }

      var path = new Path();
      path.moveTo(lastDispatchedX, lastDispatchedY);
      var targetX = lastDispatchedX;
      var targetY = lastDispatchedY;

      for (var i = 0; i < pendingPoints.length; i++) {
        var pt = pendingPoints[i];
        path.lineTo(pt.x, pt.y);
        targetX = pt.x;
        targetY = pt.y;
      }
      if (pendingPoints.length === 0) {
        path.lineTo(lastDispatchedX, lastDispatchedY);
      }

      var segDur = Math.min(80, Math.max(18, pendingPoints.length * 16));
      var willContinue = !pendingRelease;
      pendingPoints = [];

      try {
        var nextStroke = activeStroke.continueStroke(path, 0, segDur, willContinue);
        var gesture = new GestureDescription.Builder().addStroke(nextStroke).build();
        lastDispatchedX = targetX;
        lastDispatchedY = targetY;

        if (!willContinue) {
          activeStroke = null;
          pointerDown = false;
          pendingRelease = false;
          inFlight = false;
          service.dispatchGesture(gesture, null, mainHandler);
          return;
        }

        activeStroke = nextStroke;
        inFlight = true;
        var cb = buildCallback(seq);
        if (!cb || !service.dispatchGesture(gesture, cb, mainHandler)) {
          resetDragState();
        }
      } catch (e) {
        resetDragState();
      }
    }

    function dispatchSimpleTap(x, y, holdMs) {
      var service = getService();
      var dur = Math.max(25, Math.min(2000, Number(holdMs) || 45));
      if (service && Build.VERSION.SDK_INT >= 24) {
        try {
          var path = new Path();
          path.moveTo(x, y);
          var stroke = new GestureDescription.StrokeDescription(path, 0, dur);
          var gesture = new GestureDescription.Builder().addStroke(stroke).build();
          if (service.dispatchGesture(gesture, null, mainHandler)) {
            return true;
          }
        } catch (e) {}
      }
      if (typeof press === "function") {
        try {
          return !!press(x, y, dur);
        } catch (e2) {}
      }
      var state = caps.getSummary(false);
      if (state.shizuku || state.root) {
        return caps.runPrivilegedShell("input tap " + x + " " + y, state).ok;
      }
      return false;
    }

    function dispatchSwipe(x1, y1, x2, y2, duration) {
      var dur = Math.max(40, Math.min(3000, Math.round(Number(duration) || 220)));
      var service = getService();
      if (service && Build.VERSION.SDK_INT >= 24) {
        try {
          var path = new Path();
          path.moveTo(x1, y1);
          path.lineTo(x2, y2);
          var stroke = new GestureDescription.StrokeDescription(path, 0, dur);
          var gesture = new GestureDescription.Builder().addStroke(stroke).build();
          if (service.dispatchGesture(gesture, null, mainHandler)) {
            return true;
          }
        } catch (e) {}
      }
      if (typeof swipe === "function") {
        try {
          return !!swipe(x1, y1, x2, y2, dur);
        } catch (e2) {}
      }
      var state = caps.getSummary(false);
      if (state.shizuku || state.root) {
        return caps.runPrivilegedShell("input swipe " + x1 + " " + y1 + " " + x2 + " " + y2 + " " + dur, state).ok;
      }
      return false;
    }

    function handleTouch(msg) {
      var action = String(msg.action || "");
      var pt = resolveXY(msg);

      if (action === "tap") {
        return dispatchSimpleTap(pt.x, pt.y, 45);
      }
      if (action === "long_press") {
        return dispatchSimpleTap(pt.x, pt.y, msg.duration || 650);
      }
      if (action === "swipe") {
        var devW = pt.devW;
        var devH = pt.devH;
        var x2 = typeof msg.nx2 === "number" ? clampCoord(msg.nx2 * devW, devW) : clampCoord(msg.x2, devW);
        var y2 = typeof msg.ny2 === "number" ? clampCoord(msg.ny2 * devH, devH) : clampCoord(msg.y2, devH);
        return dispatchSwipe(pt.x, pt.y, x2, y2, msg.duration || 220);
      }

      if (action === "down") {
        resetDragState();
        pointerDown = true;
        pointerIdSeq++;
        activePointerSeq = pointerIdSeq;
        downX = pt.x;
        downY = pt.y;
        downAt = Date.now();
        lastDispatchedX = pt.x;
        lastDispatchedY = pt.y;
        dragTrail = [[pt.x, pt.y]];

        var service = getService();
        if (service && canContinueStroke) {
          var cb = buildCallback(activePointerSeq);
          if (cb) {
            try {
              var path = new Path();
              path.moveTo(pt.x, pt.y);
              path.lineTo(pt.x, pt.y);
              var stroke = new GestureDescription.StrokeDescription(path, 0, 25, true);
              var gesture = new GestureDescription.Builder().addStroke(stroke).build();
              activeStroke = stroke;
              inFlight = true;
              if (service.dispatchGesture(gesture, cb, mainHandler)) {
                return true;
              }
            } catch (e) {}
          }
          resetDragState();
          pointerDown = true;
          downX = pt.x;
          downY = pt.y;
          downAt = Date.now();
          dragTrail = [[pt.x, pt.y]];
        }
        return true;
      }

      if (action === "move") {
        if (!pointerDown) return false;
        var lastTrailPt = dragTrail[dragTrail.length - 1];
        if (!lastTrailPt || Math.abs(lastTrailPt[0] - pt.x) >= 2 || Math.abs(lastTrailPt[1] - pt.y) >= 2) {
          dragTrail.push([pt.x, pt.y]);
        }
        if (activeStroke && canContinueStroke) {
          pendingPoints.push({ x: pt.x, y: pt.y });
          if (!inFlight) {
            flushPendingStroke(activePointerSeq);
          }
        }
        return true;
      }

      if (action === "up") {
        if (!pointerDown) return false;
        if (activeStroke && canContinueStroke) {
          pendingPoints.push({ x: pt.x, y: pt.y });
          pendingRelease = true;
          if (!inFlight) {
            flushPendingStroke(activePointerSeq);
          }
          return true;
        }

        // Fallback mode: execute tap or swipe based on movement & elapsed time
        var dx = pt.x - downX;
        var dy = pt.y - downY;
        var dist = Math.sqrt(dx * dx + dy * dy);
        var held = Math.max(40, Date.now() - downAt);
        resetDragState();

        if (dist < 10) {
          return dispatchSimpleTap(pt.x, pt.y, held > 320 ? Math.min(held, 1200) : 45);
        }
        return dispatchSwipe(downX, downY, pt.x, pt.y, Math.min(800, Math.max(80, held)));
      }

      if (action === "cancel") {
        if (activeStroke && canContinueStroke) {
          pendingRelease = true;
          if (!inFlight) flushPendingStroke(activePointerSeq);
          return true;
        }
        resetDragState();
        return true;
      }

      return false;
    }

    function adjustVolume(direction) {
      try {
        var am = context.getSystemService(Context.AUDIO_SERVICE);
        if (am) {
          am.adjustVolume(direction, AudioManager.FLAG_SHOW_UI);
          return true;
        }
      } catch (e) {}
      var state = caps.getSummary(false);
      if (state.shizuku || state.root) {
        var key = direction > 0 ? 24 : (direction < 0 ? 25 : 164);
        return caps.runPrivilegedShell("input keyevent " + key, state).ok;
      }
      return false;
    }

    function handleNav(msg) {
      var action = String(msg.action || "");
      var service = getService();
      var state = caps.getSummary(false);

      if (action === "back") {
        if (service && service.performGlobalAction(1)) return true;
        if (typeof back === "function" && back()) return true;
        return caps.runPrivilegedShell("input keyevent 4", state).ok;
      }
      if (action === "home") {
        if (service && service.performGlobalAction(2)) return true;
        if (typeof home === "function" && home()) return true;
        return caps.runPrivilegedShell("input keyevent 3", state).ok;
      }
      if (action === "recents") {
        if (service && service.performGlobalAction(3)) return true;
        if (typeof recents === "function" && recents()) return true;
        return caps.runPrivilegedShell("input keyevent 187", state).ok;
      }
      if (action === "notifications") {
        if (service && service.performGlobalAction(4)) return true;
        if (typeof notifications === "function" && notifications()) return true;
        return caps.runPrivilegedShell("cmd statusbar expand-notifications", state).ok;
      }
      if (action === "quick_settings") {
        if (service && service.performGlobalAction(5)) return true;
        if (typeof quickSettings === "function" && quickSettings()) return true;
        return caps.runPrivilegedShell("cmd statusbar expand-settings", state).ok;
      }
      if (action === "power_dialog") {
        if (service && service.performGlobalAction(6)) return true;
        return false;
      }
      if (action === "split_screen") {
        if (service && service.performGlobalAction(7)) return true;
        return false;
      }
      if (action === "lock") {
        if (service && Build.VERSION.SDK_INT >= 28 && service.performGlobalAction(8)) return true;
        return caps.runPrivilegedShell("input keyevent 26", state).ok;
      }
      if (action === "screenshot") {
        if (service && Build.VERSION.SDK_INT >= 28 && service.performGlobalAction(9)) return true;
        return caps.runPrivilegedShell("input keyevent 120", state).ok;
      }
      if (action === "wake") {
        try { device.wakeUp(); } catch (e) {}
        if (state.shizuku || state.root) {
          caps.runPrivilegedShell("input keyevent 224", state);
        }
        return true;
      }
      if (action === "vol_up") return adjustVolume(AudioManager.ADJUST_RAISE);
      if (action === "vol_down") return adjustVolume(AudioManager.ADJUST_LOWER);
      if (action === "vol_mute") {
        try {
          var am = context.getSystemService(Context.AUDIO_SERVICE);
          if (am && Build.VERSION.SDK_INT >= 23) {
            am.adjustVolume(AudioManager.ADJUST_TOGGLE_MUTE, AudioManager.FLAG_SHOW_UI);
            return true;
          }
        } catch (e) {}
        return caps.runPrivilegedShell("input keyevent 164", state).ok;
      }
      return false;
    }

    function findEditableFocus(service) {
      if (!service) return null;
      try {
        var focused = service.findFocus(AccessibilityNodeInfo.FOCUS_INPUT);
        if (focused && focused.isEditable()) return focused;
      } catch (e) {}

      try {
        var rootNode = service.getRootInActiveWindow();
        if (!rootNode) return null;
        var queue = [rootNode];
        var fallbackEditable = null;
        while (queue.length > 0) {
          var node = queue.shift();
          if (!node) continue;
          if (node.isEditable()) {
            if (node.isFocused()) return node;
            if (!fallbackEditable) fallbackEditable = node;
          }
          var cnt = node.getChildCount();
          for (var i = 0; i < cnt; i++) {
            queue.push(node.getChild(i));
          }
        }
        return fallbackEditable;
      } catch (e2) {
        return null;
      }
    }

    function safeSetClipboard(text) {
      try {
        if (typeof setClip === "function") {
          setClip(String(text));
          return true;
        }
      } catch (e) {}
      return false;
    }

    function handleText(msg) {
      var mode = String(msg.mode || "input");
      var text = msg.text != null ? String(msg.text) : "";
      var keyCode = msg.keyCode ? String(msg.keyCode) : "";
      var service = getService();
      var state = caps.getSummary(false);

      if (mode === "key") {
        if (keyCode === "ESCAPE") return handleNav({ action: "back" });
        if (keyCode === "HOME") return handleNav({ action: "home" });
        if (keyCode === "ENTER") {
          if (state.shizuku || state.root) {
            if (caps.runPrivilegedShell("input keyevent 66", state).ok) return true;
          }
          var enterNode = findEditableFocus(service);
          if (enterNode && Build.VERSION.SDK_INT >= 30) {
            try {
              var enterAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER.getId();
              if (enterNode.performAction(enterAction)) return true;
            } catch (e) {}
          }
          return false;
        }
        if (keyCode === "BACKSPACE") {
          if (state.shizuku || state.root) {
            if (caps.runPrivilegedShell("input keyevent 67", state).ok) return true;
          }
          var delNode = findEditableFocus(service);
          if (delNode) {
            var cur = String(delNode.getText() || "");
            if (cur.length > 0) {
              var selStart = delNode.getTextSelectionStart();
              var selEnd = delNode.getTextSelectionEnd();
              var nextText;
              if (selStart >= 0 && selEnd > selStart && selEnd <= cur.length) {
                nextText = cur.slice(0, selStart) + cur.slice(selEnd);
              } else if (selStart > 0 && selStart <= cur.length) {
                nextText = cur.slice(0, selStart - 1) + cur.slice(selStart);
              } else {
                nextText = cur.slice(0, cur.length - 1);
              }
              var args = new Bundle();
              args.putCharSequence(AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, nextText);
              return !!delNode.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT, args);
            }
          }
          return false;
        }
        if (keyCode === "TAB" && (state.shizuku || state.root)) {
          return caps.runPrivilegedShell("input keyevent 61", state).ok;
        }
        return false;
      }

      if (!text) return false;

      // Always update Android clipboard when pasting, or paste via AccessibilityNodeInfo
      if (mode === "paste") {
        safeSetClipboard(text);
        var pasteTarget = findEditableFocus(service);
        if (pasteTarget && pasteTarget.performAction(AccessibilityNodeInfo.ACTION_PASTE)) {
          return true;
        }
        return true;
      }

      // Standard text input: try accessibility paste first (inserts at cursor cleanly even for Chinese!)
      var target = findEditableFocus(service);
      if (target) {
        safeSetClipboard(text);
        if (target.performAction(AccessibilityNodeInfo.ACTION_PASTE)) {
          return true;
        }
        var existing = String(target.getText() || "");
        var bundle = new Bundle();
        bundle.putCharSequence(AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, existing + text);
        if (target.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT, bundle)) {
          return true;
        }
      }

      // ASCII fallback via Shizuku/Root input text
      if ((state.shizuku || state.root) && /^[\x20-\x7e]+$/.test(text)) {
        var escaped = text.replace(/([\\"'`$&|;<>()\[\]{}*?!~#\s])/g, "\\$1");
        if (caps.runPrivilegedShell("input text " + escaped, state).ok) {
          return true;
        }
      }

      safeSetClipboard(text);
      return false;
    }

    return {
      handleTouch: handleTouch,
      handleNav: handleNav,
      handleText: handleText,
      resetDragState: resetDragState
    };
  }

  if (typeof module !== "undefined" && module.exports) {
    module.exports = { createTouchInput: createTouchInput };
  } else {
    root.K50TouchInput = { createTouchInput: createTouchInput };
  }
})(typeof global !== "undefined" ? global : this);
