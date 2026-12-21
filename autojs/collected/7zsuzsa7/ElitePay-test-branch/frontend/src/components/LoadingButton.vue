<template>
  <button v-bind="$attrs" :disabled="loading || $attrs.disabled">
    <span v-if="loading" class="spinner"></span>
    <slot />
  </button>
</template>

<script setup>
defineProps({ loading: Boolean })
defineOptions({ inheritAttrs: false })
</script>
