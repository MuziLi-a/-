<script setup>
import { useAppStore } from './stores/app'

const appStore = useAppStore()
</script>

<template>
  <el-config-provider>
    <div class="app-shell">
      <header class="app-header">
        <span class="app-title">{{ appStore.name }}</span>
        <span class="app-subtitle">全栈骨架 · Spring Boot 3 + Vue 3 + MySQL 8</span>
      </header>
      <main class="app-main">
        <router-view />
      </main>
    </div>
  </el-config-provider>
</template>

<style>
* { box-sizing: border-box; }
body { margin: 0; font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif; }
.app-shell { min-height: 100vh; background: #f5f7fa; }
.app-header {
  display: flex;
  align-items: baseline;
  gap: 16px;
  padding: 18px 32px;
  background: #fff;
  border-bottom: 1px solid #e4e7ed;
}
.app-title { font-size: 20px; font-weight: 700; color: #1f2937; }
.app-subtitle { font-size: 13px; color: #6b7280; }
.app-main { padding: 24px 32px; }
</style>
