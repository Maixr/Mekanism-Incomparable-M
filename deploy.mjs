// 部署构建产物到本机 PCL 实例（带时间戳备份 + 占用检测）
// 用法: node deploy.mjs [实例版本目录名]
//   不带参数时自动选 versions 下 "AENX-*" 里版本号最大、且有 mods 目录的那个实例
import fs from "node:fs";
import path from "node:path";
import { fileURLToPath } from "node:url";

const root = path.dirname(fileURLToPath(import.meta.url)); // 工作区路径带空格，不能用 URL.pathname（会变 %20）
const SRC = path.join(root, "build", "libs", "mekanism_incomparable-1.21.1-1.1.2.jar");
const NAME = "mekanism_incomparable-1.21.1-1.1.2.jar";
const VERSIONS = "D:/.minecraft/versions";

function pickInstance() {
  if (process.argv[2]) return process.argv[2];
  const cands = fs.readdirSync(VERSIONS)
    .filter((n) => n.startsWith("AENX-"))
    .filter((n) => fs.existsSync(path.join(VERSIONS, n, "mods")))
    .sort((a, b) => a.localeCompare(b, undefined, { numeric: true }));
  return cands[cands.length - 1];
}

const INSTANCE = pickInstance();
if (!INSTANCE) { console.error("[FAIL] versions 下找不到带 mods 目录的 AENX-* 实例"); process.exit(1); }
const DSTDIR = path.join(VERSIONS, INSTANCE, "mods");
const DST = path.join(DSTDIR, NAME);
const stamp = new Date().toISOString().replace(/[-:T]/g, "").slice(0, 14);
const BAK = DST + ".bak-" + stamp;
const KEEP = 5;

const info = (p) => { const s = fs.statSync(p); return s.size + " bytes  " + s.mtime.toISOString(); };

if (!fs.existsSync(SRC)) { console.error("[FAIL] 找不到构建产物: " + SRC); process.exit(1); }
console.log("[..] instance: " + INSTANCE);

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

const olds = fs.readdirSync(DSTDIR).filter((n) => n.startsWith(NAME + ".bak-")).sort().reverse();
for (const n of olds.slice(KEEP)) {
  try { fs.unlinkSync(path.join(DSTDIR, n)); console.log("   pruned: " + n); } catch {}
}
