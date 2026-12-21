/**
 * Audible alert for payout tasks that fell through to manual handling.
 *
 * A task on 'manual' is stuck until a person picks it up, and the count only
 * shows on the payout page — an operator working elsewhere had no way to learn
 * about one except by going to look.
 *
 * The sound is synthesised rather than shipped: a short two-note melody repeated
 * a few times through the Web Audio API, then the count spoken over
 * speechSynthesis. No audio file to bundle, nothing to fetch, and the spoken
 * line carries the number so it is useful even when the screen isn't visible.
 *
 * Browsers refuse to play audio until the page has been interacted with, which
 * is why unlock() exists and why the toggle that enables alerts calls it: the
 * click that turns them on is the gesture that makes them possible.
 */

let audioCtx = null;

function ctx() {
  if (!audioCtx) {
    const AC = window.AudioContext || window.webkitAudioContext;
    if (!AC) return null;
    audioCtx = new AC();
  }
  // Chrome suspends the context when it is created outside a gesture.
  if (audioCtx.state === 'suspended') audioCtx.resume().catch(() => {});
  return audioCtx;
}

/**
 * Two rising notes, repeated `cycles` times — a short melodic reminder rather
 * than a single blip that's easy to miss when you've stepped away. Distinct
 * from OS notification sounds. Returns the total duration in seconds so the
 * caller can hold the spoken line until the music finishes.
 */
export function chime(volume = 0.25, cycles = 1) {
  const ac = ctx();
  if (!ac) return 0;
  const now = ac.currentTime;
  const notes = [880, 1174.66];
  const noteGap = 0.18;               // stagger between the two notes of one motif
  const period = noteGap + 0.4 + 0.16; // one motif + a short silence before the repeat
  for (let c = 0; c < cycles; c++) {
    const base = now + c * period;
    notes.forEach((freq, i) => {
      const at = base + i * noteGap;
      const osc = ac.createOscillator();
      const gain = ac.createGain();
      osc.type = 'sine';
      osc.frequency.value = freq;
      // Ramped rather than switched, so it reads as a chime instead of a click.
      gain.gain.setValueAtTime(0.0001, at);
      gain.gain.exponentialRampToValueAtTime(volume, at + 0.02);
      gain.gain.exponentialRampToValueAtTime(0.0001, at + 0.38);
      osc.connect(gain);
      gain.connect(ac.destination);
      osc.start(at);
      osc.stop(at + 0.4);
    });
  }
  return cycles * period;
}

// How many times the motif repeats on a real alert. Bump for a longer, harder-
// to-miss reminder; the toggle's confirmation beep stays a single quiet motif.
const ALERT_CYCLES = 3;

export function speak(text, lang = 'zh-CN') {
  const synth = window.speechSynthesis;
  if (!synth || !text) return;
  try {
    synth.cancel(); // drop anything queued, so alerts can't pile into a monologue
    const u = new SpeechSynthesisUtterance(text);
    u.lang = lang;
    u.rate = 0.95;
    synth.speak(u);
  } catch { /* voice unavailable — the chime already carried the alert */ }
}

/**
 * Chime (repeated melody), then announce the count. Called on a real alert.
 * `cycles` (how many times the motif repeats) is an operator preference; falls
 * back to ALERT_CYCLES when not given.
 */
export function alertManual(text, lang, cycles) {
  const n = Math.max(1, Number(cycles) || ALERT_CYCLES);
  const dur = chime(0.25, n);
  // Let the whole melody finish before the voice starts, or they talk over each other.
  setTimeout(() => speak(text, lang), Math.round(dur * 1000) + 150);
}

/** Prime audio from inside a user gesture so later, unprompted alerts can play. */
export function unlock() {
  const ac = ctx();
  if (!ac) return false;
  chime(0.12); // quiet confirmation that sound works, and the gesture that unlocks it
  return true;
}
