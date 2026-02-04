const fs = require("fs");
const path = require("path");

function linkIfMissing(linkName, target) {
  const linkPath = path.join(__dirname, "..", "node_modules", linkName);
  try {
    if (fs.existsSync(linkPath)) fs.rmSync(linkPath, { recursive: true, force: true });
  } catch {}
  fs.symlinkSync(target, linkPath, "junction");
  console.log(`Symlinked ${linkName} -> ${target}`);
}

linkIfMissing("ReactAndroid", "react-native/ReactAndroid");
linkIfMissing("ReactCommon", "react-native/ReactCommon");
