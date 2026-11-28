// 部署构建产物到 AENX-0.4.2 实例（带备份 / 带占用检测）
// 用法: node deploy.mjs  或双击 deploy.cmd
import fs from "node:fs";
import path from "node:path";
import { fileURLToPath } from "node:url";

const root = path.dirname(fileURLToPath(import.meta.url)); // 工作区路径带空格，不能用 URL.pathname（会变 %20）
const SRC = path.join(root, "build", "libs", "mekanism_incomparable-1.21.1-1.1.2.jar");
const DSTDIR = "D:/.minecraft/versions/AENX-0.4.2/mods";
const NAME = "mekanism_incomparable-1.21.1-1.1.2.jar";
const DST = path.join(DSTDIR, NAME);
// 备份名带时间戳：绝不再覆盖上一次备份（曾经把原始发布 jar 的备份冲掉过）
const stamp = new Date().toISOString().replace(/[-:T]/g, "").slice(0, 14);
const BAK = DST + ".bak-" + stamp;
const KEEP = 5;

const info = (p) => { const s = fs.statSync(p); return s.size + " bytes  " + s.mtime.toISOString(); };

if (!fs.existsSync(SRC)) { console.error("[FAIL] 找不到构建产物: " + SRC); process.exit(1); }
if (!fs.existsSync(DSTDIR)) { console.error("[FAIL] 实例 mods 目录不存在: " + DSTDIR); process.exit(1); }

if (fs.existsSync(DST)) {
  try { fs.copyFileSync(DST, BAK); }
  catch (e) { console.error("[FAIL] 无法备份实例 jar（游戏是否还在运行？）: " + e.code); process.exit(2); }
}
try { fs.copyFileSync(SRC, DST); }
catch (e) { console.error("[FAIL] 写入失败（游戏是否还在运行？）: " + e.code); process.exit(2); }

console.log("[OK] deployed");
console.log("   src : " + path.basename(SRC) + "  " + info(SRC));
console.log("   dst : " + path.basename(DST) + "  " + info(DST));
if (fs.existsSync(BAK)) console.log("   bak : " + path.basename(BAK) + "  " + info(BAK));

// 只保留最近 KEEP 份 .bak-*，避免 mods 目录越堆越大
const olds = fs.readdirSync(DSTDIR)
  .filter((n) => n.startsWith(NAME + ".bak-"))
  .sort()
  .reverse();
for (const n of olds.slice(KEEP)) {
  try { fs.unlinkSync(path.join(DSTDIR, n)); console.log("   pruned: " + n); } catch {}
}
