# The host contract classes (PluginInfo and the AIDL stubs) cross the process boundary by name.
# zh-CN: 宿主契约类 (PluginInfo 与 AIDL 桩) 按类名跨进程传递.
-keep class org.autojs.plugin.** { *; }
-dontwarn kotlinx.parcelize.Parcelize

# ---------------------------------------------------------------------------------------------------------------------
# Apache POI 5.5.1 inside libs/poi-shaded-5.5.1.jar (roadmap D26, D27, P0.1). The spike of P0.1 runs every rule below
# under R8 full mode on API 24 and API 33; a rule is only narrowed together with a new spike run.
# zh-CN: libs/poi-shaded-5.5.1.jar 中的 Apache POI 5.5.1 (路线图 D26, D27, P0.1). P0.1 的 spike 在 API 24 与 API 33 上以 R8 full mode
# 验证下列全部规则; 收窄任何规则都要重新跑一次 spike.
# ---------------------------------------------------------------------------------------------------------------------

# XMLBeans and the compiled OOXML schemas: each schema type system is found by the name of its TypeSystemHolder, which
# reads the .xsb resources next to it, and the binary schemas name the generated interfaces and *Impl classes, which
# XMLBeans loads and instantiates reflectively. Word processing, presentation and Visio schemas are never parsed by a
# spreadsheet. The command line tools of XMLBeans (schema compiler front ends, instance generators) are dropped.
# zh-CN: XMLBeans 与编译后的 OOXML schema: 每个 schema 类型系统按其 TypeSystemHolder 的类名查找, 由它读取同目录的 .xsb 资源; 二进制
# schema 记录生成的接口与 *Impl 类名, XMLBeans 反射加载并实例化它们. 表格不会解析文字处理, 演示文稿与 Visio 的 schema.
# XMLBeans 的命令行工具 (schema 编译器前端, 实例生成器) 不保留.
-keep class !org.apache.xmlbeans.impl.tool.**,!org.apache.xmlbeans.impl.inst2xsd.**,!org.apache.xmlbeans.impl.xsd2inst.**,org.apache.xmlbeans.** { *; }
-keep class org.apache.poi.schemas.** { *; }
-keep class !org.openxmlformats.schemas.wordprocessingml.**,!org.openxmlformats.schemas.presentationml.**,org.openxmlformats.schemas.** { *; }
-keep class !com.microsoft.schemas.office.visio.**,com.microsoft.schemas.** { *; }

# Classes that read a resource next to themselves (Class.getResourceAsStream with a relative name) must stay in their
# package: the formula function table of the evaluator and the built-in table styles. Without this rule R8 moves them
# and every formula evaluation fails with "resource 'functionMetadata.txt' not found" (P0.1 spike).
# zh-CN: 读取同目录资源的类 (Class.getResourceAsStream 使用相对名) 必须留在原包中: 公式求值器的函数表与内置表格样式. 缺少此规则时
# R8 会移动它们, 所有公式求值都以 "resource 'functionMetadata.txt' not found" 失败 (P0.1 spike).
-keep,allowshrinking,allowoptimization class org.apache.poi.ss.formula.function.FunctionMetadataReader
-keep,allowshrinking,allowoptimization class org.apache.poi.xssf.usermodel.XSSFBuiltinTableStyle

# WorkbookFactory finds the HSSF and XSSF workbook factories through ServiceLoader.
# zh-CN: WorkbookFactory 经 ServiceLoader 查找 HSSF 与 XSSF 工作簿工厂.
-keep class * implements org.apache.poi.ss.usermodel.WorkbookProvider { <init>(); }

# EncryptionMode names the EncryptionInfo builders (standard, agile, binary RC4, CryptoAPI) by class name; the builders
# create their encryptors and decryptors and the XML descriptors of agile encryption.
# zh-CN: EncryptionMode 按类名指定 EncryptionInfo 构建器 (standard, agile, 二进制 RC4, CryptoAPI); 构建器再创建加密器, 解密器与
# agile 加密的 XML 描述.
-keep class org.apache.poi.poifs.crypt.** { *; }

# log4j-api: the logger classes are created by name (message factories, flow message factory, property sources listed in
# META-INF/services), and the provider of the plugin is created by name from the log4j.provider system property and the
# service file of the app module.
# zh-CN: log4j-api: 记录器相关类按类名创建 (消息工厂, 流程消息工厂, META-INF/services 登记的属性源); 插件自己的 provider 由系统属性
# log4j.provider 与 app 模块的服务文件按类名创建.
-keep class org.apache.logging.log4j.** { *; }
-keep class io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.AndroidLog4jProvider { <init>(); }
-keep class io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.AndroidLog4jContextFactory { <init>(); }

# The relocated StAX API finds its factories by class name (system properties set by PoiRuntime, then META-INF/services).
# zh-CN: 重定位后的 StAX API 按类名查找工厂 (先读 PoiRuntime 设置的系统属性, 再读 META-INF/services).
-keep class com.fasterxml.aalto.stax.InputFactoryImpl { <init>(); }
-keep class com.fasterxml.aalto.stax.OutputFactoryImpl { <init>(); }
-keep class com.fasterxml.aalto.stax.EventFactoryImpl { <init>(); }

# Optional dependencies of POI and its libraries that the plugin does not ship and no spreadsheet path reaches: AWT,
# Swing and ImageIO (rendering and image sizing, roadmap D28), XML signatures, OSGi, Batik, PDFBox, Bouncy Castle, the
# compression codecs of commons-compress, ASM and Saxon. Generated from build/outputs/mapping/<variant>/missing_rules.txt.
# zh-CN: POI 及其依赖中插件不打包, 表格路径也不会触达的可选依赖: AWT, Swing 与 ImageIO (渲染与图片尺寸, 路线图 D28), XML 签名, OSGi,
# Batik, PDFBox, Bouncy Castle, commons-compress 的压缩编解码器, ASM 与 Saxon. 依据 build/outputs/mapping/<variant>/missing_rules.txt 整理.
-dontwarn java.awt.**
-dontwarn javax.imageio.**
-dontwarn javax.swing.**
-dontwarn javax.xml.crypto.**
-dontwarn org.osgi.**
-dontwarn org.apache.batik.**
-dontwarn org.apache.jcp.xml.dsig.**
-dontwarn org.apache.xml.security.**
-dontwarn org.bouncycastle.**
-dontwarn org.tukaani.xz.**
-dontwarn com.github.luben.zstd.**
-dontwarn net.sf.saxon.**
-dontwarn com.github.javaparser.**
-dontwarn org.ietf.jgss.**
-dontwarn org.w3c.dom.events.**
-dontwarn org.w3c.dom.svg.**
-dontwarn org.w3c.dom.traversal.**
-dontwarn aQute.bnd.annotation.**
-dontwarn edu.umd.cs.findbugs.annotations.**
-dontwarn com.google.errorprone.annotations.**

# poi-ooxml references about 245 schema types that poi-ooxml-lite does not ship (roadmap D26): charts, DrawingML text and
# effects, VML, Office Math, digital signatures, pivot caches and some spreadsheetml types such as CTGradientFill,
# CTCellStyles and CTFilterColumn. XMLBeans keeps unknown elements as generic XML, so loading and saving still preserve
# them (spike item liteSchema); only generated accessors that return such a type throw NoClassDefFoundError when called.
# zh-CN: poi-ooxml 引用了约 245 个 poi-ooxml-lite 不包含的 schema 类型 (路线图 D26): 图表, DrawingML 文字与效果, VML, Office Math,
# 数字签名, 数据透视缓存, 以及 CTGradientFill, CTCellStyles, CTFilterColumn 等部分 spreadsheetml 类型. XMLBeans 把未知元素保留为
# 通用 XML, 因此读取与保存仍会原样保留它们 (spike 条目 liteSchema); 只有返回这类类型的生成访问器在被调用时抛 NoClassDefFoundError.
-dontwarn org.openxmlformats.schemas.**
-dontwarn com.microsoft.schemas.**
