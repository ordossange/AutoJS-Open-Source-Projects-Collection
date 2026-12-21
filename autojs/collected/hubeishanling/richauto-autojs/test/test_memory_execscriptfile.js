/**
 * 测试 engines.execScriptFileFromMemory 功能
 */

console.log("=== 开始测试 engines.execScriptFileFromMemory ===\n");

// 创建一个测试用的内存脚本注册器
const testRegistry = {
    scripts: {
        "main.js": `
            "ui";
            console.log("✓ Main script loaded from memory");
            console.log("✓ Script name:", $files.getName());
            
            // 测试 require 相对路径
            const utils = require("./lib/utils");
            utils.greet("World");
            
            // 测试 require 子模块
            const math = require("./lib/math");
            console.log("✓ 2 + 3 =", math.add(2, 3));
            
            console.log("✓ Main script completed");
        `,
        
        "lib/utils.js": `
            console.log("✓ Utils module loaded");
            
            module.exports = {
                greet(name) {
                    console.log("✓ Hello,", name, "from utils!");
                }
            };
        `,
        
        "lib/math.js": `
            console.log("✓ Math module loaded");
            
            module.exports = {
                add(a, b) {
                    return a + b;
                },
                
                multiply(a, b) {
                    return a * b;
                }
            };
        `,
        
        "test-config.js": `
            console.log("✓ Script with config loaded");
            console.log("✓ Working directory:", $files.cwd());
            console.log("✓ Engine arguments:", JSON.stringify(engines.myEngine().execArgv));
        `
    },
    
    getDecryptedScript(path) {
        // 规范化路径
        let normalizedPath = path;
        
        // 移除前导 ./
        while (normalizedPath.startsWith("./")) {
            normalizedPath = normalizedPath.substring(2);
        }
        
        // 自动添加 .js 扩展名
        if (!normalizedPath.toLowerCase().endsWith(".js")) {
            normalizedPath = normalizedPath + ".js";
        }
        
        console.log("Registry.getDecryptedScript:", path, "->", normalizedPath);
        
        const script = this.scripts[normalizedPath];
        if (script) {
            console.log("  Found, length:", script.length);
        } else {
            console.log("  Not found");
        }
        
        return script || null;
    }
};

// 测试1：基本执行
console.log("\n--- 测试1：基本执行 ---");
try {
    const exec1 = engines.execScriptFileFromMemory("main.js", testRegistry);
    console.log("✓ 脚本执行启动成功");
    
    // 等待执行完成
    exec1.getEngine().waitForEnd();
    console.log("✓ 脚本执行完成\n");
} catch (e) {
    console.error("✗ 测试1失败:", e.message);
    console.error(e.stack);
}

// 测试2：带配置参数
console.log("\n--- 测试2：带配置参数 ---");
try {
    const config = {
        workingDirectory: "/sdcard/test",
        arguments: {
            username: "测试用户",
            debug: true
        }
    };
    
    const exec2 = engines.execScriptFileFromMemory("test-config.js", testRegistry, config);
    console.log("✓ 带配置的脚本执行启动成功");
    
    exec2.getEngine().waitForEnd();
    console.log("✓ 带配置的脚本执行完成\n");
} catch (e) {
    console.error("✗ 测试2失败:", e.message);
    console.error(e.stack);
}

// 测试3：路径规范化
console.log("\n--- 测试3：路径规范化 ---");
try {
    // 测试各种路径格式
    const paths = [
        "main",           // 缺少扩展名
        "main.js",        // 标准格式
        "memory://main.js", // 带前缀
        "/main.js"        // 前导斜杠
    ];
    
    for (const path of paths) {
        console.log(`测试路径: "${path}"`);
        try {
            const exec = engines.execScriptFileFromMemory(path, testRegistry);
            exec.getEngine().waitForEnd();
            console.log(`  ✓ 路径 "${path}" 执行成功`);
        } catch (e) {
            console.log(`  ✗ 路径 "${path}" 执行失败:`, e.message);
        }
    }
    console.log("✓ 路径规范化测试完成\n");
} catch (e) {
    console.error("✗ 测试3失败:", e.message);
    console.error(e.stack);
}

// 测试4：错误处理
console.log("\n--- 测试4：错误处理 ---");
try {
    const exec = engines.execScriptFileFromMemory("notfound.js", testRegistry);
    exec.getEngine().waitForEnd();
    console.error("✗ 应该抛出错误但没有");
} catch (e) {
    console.log("✓ 正确捕获错误:", e.message);
}

// 测试5：无效的 registry
console.log("\n--- 测试5：无效的 registry ---");
try {
    engines.execScriptFileFromMemory("main.js", "invalid registry");
    console.error("✗ 应该抛出类型错误但没有");
} catch (e) {
    console.log("✓ 正确捕获类型错误:", e.message);
}

console.log("\n=== 所有测试完成 ===");
