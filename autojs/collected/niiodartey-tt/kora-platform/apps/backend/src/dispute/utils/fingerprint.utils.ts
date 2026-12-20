/**
 * Fingerprint comparison utilities for multi-vector matching
 */

// Cosine similarity for CLIP embeddings (512-float arrays)
export function cosineSimilarity(a: number[], b: number[]): number {
  if (a.length !== b.length) return 0;

  let dotProduct = 0;
  let normA = 0;
  let normB = 0;

  for (let i = 0; i < a.length; i++) {
    dotProduct += a[i] * b[i];
    normA += a[i] * a[i];
    normB += b[i] * b[i];
  }

  const denominator = Math.sqrt(normA) * Math.sqrt(normB);
  if (denominator === 0) return 0;

  return dotProduct / denominator;
}

// Histogram intersection for color signatures
export function histogramIntersection(a: number[], b: number[]): number {
  if (a.length !== b.length) return 0;

  let intersection = 0;
  let sumA = 0;
  let sumB = 0;

  for (let i = 0; i < a.length; i++) {
    intersection += Math.min(a[i], b[i]);
    sumA += a[i];
    sumB += b[i];
  }

  const denominator = Math.min(sumA, sumB);
  if (denominator === 0) return 0;

  return intersection / denominator;
}

// Hamming distance (normalized) for edge maps (binary arrays)
export function hammingDistance(a: number[], b: number[]): number {
  if (a.length !== b.length) return 0;

  let matches = 0;
  for (let i = 0; i < a.length; i++) {
    if (a[i] === b[i]) matches++;
  }

  return matches / a.length;
}

// Euclidean similarity for texture signatures
export function euclideanSimilarity(a: number[], b: number[]): number {
  if (a.length !== b.length) return 0;

  let sumSquaredDiff = 0;
  for (let i = 0; i < a.length; i++) {
    const diff = a[i] - b[i];
    sumSquaredDiff += diff * diff;
  }

  const distance = Math.sqrt(sumSquaredDiff);
  // Convert distance to similarity (0-1 range)
  // Using exponential decay: e^(-distance/scale)
  return Math.exp(-distance / (a.length * 0.1));
}

// Shape alignment for geometric proportions
export function shapeAlignment(a: number[], b: number[]): number {
  if (a.length !== b.length) return 0;

  let totalDiff = 0;
  for (let i = 0; i < a.length; i++) {
    const maxVal = Math.max(a[i], b[i]);
    if (maxVal === 0) continue;
    totalDiff += Math.abs(a[i] - b[i]) / maxVal;
  }

  return 1 - totalDiff / a.length;
}

// Calculate GPS distance in meters (Haversine formula)
export function calculateGPSDistance(
  lat1: number,
  lon1: number,
  lat2: number,
  lon2: number,
): number {
  const R = 6371000; // Earth's radius in meters
  const dLat = toRad(lat2 - lat1);
  const dLon = toRad(lon2 - lon1);

  const a =
    Math.sin(dLat / 2) * Math.sin(dLat / 2) +
    Math.cos(toRad(lat1)) *
      Math.cos(toRad(lat2)) *
      Math.sin(dLon / 2) *
      Math.sin(dLon / 2);

  const c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
  return R * c;
}

function toRad(deg: number): number {
  return deg * (Math.PI / 180);
}

// Confidence calculation based on score and category
export function calculateConfidence(
  score: number,
  categoryWeight: number,
): number {
  // Higher confidence for extreme scores (very high or very low)
  const distanceFromMiddle = Math.abs(score - 0.5) * 2;
  return 0.5 + distanceFromMiddle * 0.5 * categoryWeight;
}

// Detect lighting condition from timestamp
export function detectLightingCondition(timestamp: Date): string {
  const hour = timestamp.getHours();
  if (hour >= 6 && hour < 10) return 'MORNING';
  if (hour >= 10 && hour < 17) return 'DAY';
  if (hour >= 17 && hour < 20) return 'EVENING';
  return 'NIGHT';
}
