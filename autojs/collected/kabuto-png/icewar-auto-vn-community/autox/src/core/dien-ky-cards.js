'use strict'

const CARD_REGION = [0, 1680, 1080, 2220]
const CARD_RANK_REGION = [0, 1680, 1080, 1900]
const MAX_PLAY_CARDS = 8
const SELECTED_CARD_MAX_TOP = 1740

function normalizeRank (text) {
  const cleaned = String(text || '').replace(/\s/g, '').replace(/[Oo]/g, '0')
  const match = cleaned.match(/^(10|[1-9])$/)
  return match ? Number(match[1]) : null
}

function insideCardRegion (bounds) {
  return Array.isArray(bounds) && bounds.length === 4 &&
    bounds[0] >= CARD_REGION[0] && bounds[2] <= CARD_REGION[2] &&
    bounds[1] >= CARD_REGION[1] && bounds[3] <= CARD_REGION[3]
}

function parseCards (ocrResults) {
  const cards = []
  ;(ocrResults || []).forEach(function (result) {
    const rank = normalizeRank(result.text)
    if (rank === null || !insideCardRegion(result.bounds)) return
    const bounds = result.bounds.map(Number)
    const x = Math.round((bounds[0] + bounds[2]) / 2)
    const duplicate = cards.some(function (card) {
      return card.rank === rank && Math.abs(card.x - x) < 12
    })
    if (!duplicate) cards.push({ rank: rank, bounds: bounds, x: x })
  })
  cards.sort(function (a, b) { return a.x - b.x })
  let highest = 0
  cards.forEach(function (card) {
    if (card.rank === 1 && highest >= 9) card.rank = 10
    highest = Math.max(highest, card.rank)
  })
  return cards.slice(0, 10)
}

function groupsByRank (cards) {
  const groups = {}
  cards.forEach(function (card) {
    if (!groups[card.rank]) groups[card.rank] = []
    groups[card.rank].push(card)
  })
  return groups
}

function addCandidate (out, kind, bonus, cards) {
  if (!cards || cards.length < 2 || cards.length > MAX_PLAY_CARDS) return
  // Each selected card contributes base acceleration, then the combination
  // applies its percentage bonus. Rank sum breaks equal-effect ties so the
  // stronger numbered set is consumed first.
  const effectiveAcceleration = cards.length * (100 + bonus)
  const rankSum = cards.reduce(function (total, card) { return total + card.rank }, 0)
  out.push({
    kind: kind,
    bonus: bonus,
    cards: cards,
    effectiveAcceleration: effectiveAcceleration,
    score: effectiveAcceleration * 100 + rankSum
  })
}

function runs (ranks, minimum) {
  const out = []
  let start = 0
  for (let i = 1; i <= ranks.length; i++) {
    if (i < ranks.length && ranks[i] === ranks[i - 1] + 1) continue
    if (i - start >= minimum) out.push(ranks.slice(start, i))
    start = i
  }
  return out
}

function chooseBestCombination (cards) {
  const groups = groupsByRank(cards)
  const ranks = Object.keys(groups).map(Number).sort(function (a, b) { return a - b })
  const candidates = []

  ranks.forEach(function (rank) {
    const same = groups[rank]
    if (same.length >= 4) addCandidate(candidates, 'four-kind', 500, same.slice(0, 4))
    if (same.length >= 3) addCandidate(candidates, 'triple', 200, same.slice(0, 3))
    if (same.length >= 2) addCandidate(candidates, 'pair', 50, same.slice(0, 2))
  })

  runs(ranks, 4).forEach(function (run) {
    let maxLength = Math.min(8, run.length)
    for (let length = 4; length <= maxLength; length++) {
      for (let start = 0; start + length <= run.length; start++) {
        let sequence = run.slice(start, start + length)
        let bonus = { 4: 20, 5: 100, 6: 200, 7: 290, 8: 320 }[length]
        ;addCandidate(candidates, 'straight-' + length, bonus, sequence.map(function (rank) { return groups[rank][0] }))
      }
    }
  })

  const pairRanks = ranks.filter(function (rank) { return groups[rank].length >= 2 })
  runs(pairRanks, 2).forEach(function (run) {
    let maxLength = Math.min(4, run.length)
    for (let length = 2; length <= maxLength; length++) {
      for (let start = 0; start + length <= run.length; start++) {
        let sequence = run.slice(start, start + length)
        let bonus = { 2: 150, 3: 320, 4: 400 }[length]
        let selected = []
        sequence.forEach(function (rank) { selected.push(groups[rank][0], groups[rank][1]) })
        ;addCandidate(candidates, 'consecutive-pairs-' + length, bonus, selected)
      }
    }
  })

  const tripleRanks = ranks.filter(function (rank) { return groups[rank].length >= 3 })
  runs(tripleRanks, 2).forEach(function (run) {
    for (let start = 0; start + 2 <= run.length; start++) {
      let selected = []
      run.slice(start, start + 2).forEach(function (rank) {
        selected.push(groups[rank][0], groups[rank][1], groups[rank][2])
      })
      ;addCandidate(candidates, 'consecutive-triples', 400, selected)
    }
  })

  candidates.sort(function (a, b) { return b.score - a.score })
  return candidates[0] || null
}

function tapPoint (card) {
  return [
    Math.round((card.bounds[0] + card.bounds[2]) / 2),
    Math.round((card.bounds[1] + card.bounds[3]) / 2)
  ]
}
function nextUnselectedTapPoint (ocrResults, rank) {
  const candidates = parseCards(ocrResults).filter(function (card) {
    return card.rank === rank && card.bounds[1] >= SELECTED_CARD_MAX_TOP
  })
  if (candidates.length === 0) return null
  return tapPoint(candidates[candidates.length - 1])
}

function selectedTapPoints (ocrResults) {
  return parseCards(ocrResults).filter(function (card) {
    return card.bounds[1] < SELECTED_CARD_MAX_TOP
  }).sort(function (a, b) {
    return b.x - a.x
  }).map(tapPoint)
}


function tapPointsForCombination (combination) {
  return (combination.cards || []).slice().sort(function (a, b) {
    return b.x - a.x
  }).map(tapPoint)
}

module.exports = {
  CARD_REGION: CARD_REGION,
  CARD_RANK_REGION: CARD_RANK_REGION,
  normalizeRank: normalizeRank,
  parseCards: parseCards,
  chooseBestCombination: chooseBestCombination,
  tapPoint: tapPoint,
  tapPointsForCombination: tapPointsForCombination,
  nextUnselectedTapPoint: nextUnselectedTapPoint,
  selectedTapPoints: selectedTapPoints
}
