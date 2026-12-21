package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto

/**
 * How an open workbook was encrypted (roadmap P2.7, D82): it was opened with [password], and the encrypted source held
 * [sourceBytes] bytes. A save keeps the encryption with this password unless the request removes or replaces it
 * ([CryptoWriter.savePassword]). Workbooks opened without a password (plain files, and xls files protected only by the
 * default key "VelvetSweatshop") carry none.
 * zh-CN: 已打开工作簿的加密情况 (路线图 P2.7, D82): 以 [password] 打开, 加密的源文件为 [sourceBytes] 字节. 保存时沿用此密码保持加密,
 * 除非请求去除或更换 ([CryptoWriter.savePassword]). 不带密码打开的工作簿 (普通文件, 以及只受默认密钥 "VelvetSweatshop" 保护的 xls)
 * 没有此对象.
 */
class BookEncryption(val password: String, val sourceBytes: Long)
