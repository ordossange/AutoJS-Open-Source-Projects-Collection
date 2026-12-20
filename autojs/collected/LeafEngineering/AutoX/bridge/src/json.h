#pragma once
// ============================================================
// json.h - 最小 JSON（对象/数组/字符串/数字/布尔/null）
//   仅用于 AutoXBridge 的 MCP 协议（stdio 一行一条 JSON），
//   不追求 RFC 全量（不支持 NaN/Infinity，数字按 double 处理）。
// ============================================================
#include <cctype>
#include <cmath>
#include <cstdio>
#include <cstdlib>
#include <string>
#include <utility>
#include <vector>

namespace jx {

struct Json {
    enum Type { Null, Bool, Number, String, Array, Object };
    Type type = Null;
    bool b = false;
    double num = 0.0;
    std::string str;
    std::vector<Json> arr;
    std::vector<std::pair<std::string, Json>> obj;

    Json() = default;

    // ---- 构造 ----
    static Json null() { return Json(); }
    static Json boolean(bool v) { Json j; j.type = Bool; j.b = v; return j; }
    static Json number(double v) { Json j; j.type = Number; j.num = v; return j; }
    static Json string(const std::string& v) { Json j; j.type = String; j.str = v; return j; }
    static Json array() { Json j; j.type = Array; return j; }
    static Json object() { Json j; j.type = Object; return j; }

    // ---- 对象/数组操作 ----
    Json& set(const std::string& k, Json v) { obj.emplace_back(k, std::move(v)); return *this; }
    Json& push(Json v) { arr.push_back(std::move(v)); return *this; }
    bool has(const std::string& k) const {
        if (type != Object) return false;
        for (auto& kv : obj)
            if (kv.first == k) return true;
        return false;
    }
    const Json* get(const std::string& k) const {
        if (type != Object) return nullptr;
        for (auto& kv : obj)
            if (kv.first == k) return &kv.second;
        return nullptr;
    }
    std::string getStr(const std::string& k, const std::string& def = "") const {
        const Json* v = get(k);
        return (v && v->type == String) ? v->str : def;
    }
    double getNum(const std::string& k, double def = 0.0) const {
        const Json* v = get(k);
        return (v && v->type == Number) ? v->num : def;
    }
    bool getBool(const std::string& k, bool def = false) const {
        const Json* v = get(k);
        return (v && v->type == Bool) ? v->b : def;
    }
    bool isString() const { return type == String; }
    std::string asString() const { return type == String ? str : std::string(); }

    // ---- 解析：失败返回 null 并写 err ----
    static Json parse(const std::string& text, std::string* err = nullptr) {
        size_t i = 0;
        const char* e = nullptr;
        Json v = parseValue(text, i, e);
        if (!e) {
            skipWs(text, i);
            if (i != text.size()) e = "trailing characters";
        }
        if (e) {
            if (err) *err = e;
            return Json();
        }
        return v;
    }

    // ---- 序列化 ----
    std::string dump() const {
        std::string out;
        dumpTo(out);
        return out;
    }

private:
    static void skipWs(const std::string& s, size_t& i) {
        while (i < s.size() && (s[i] == ' ' || s[i] == '\t' || s[i] == '\r' || s[i] == '\n')) ++i;
    }
    static bool lit(const std::string& s, size_t& i, const char* word) {
        size_t n = std::char_traits<char>::length(word);
        if (s.compare(i, n, word) != 0) return false;
        i += n;
        return true;
    }
    static Json parseValue(const std::string& s, size_t& i, const char*& err) {
        skipWs(s, i);
        if (i >= s.size()) { err = "unexpected end"; return Json(); }
        const char c = s[i];
        if (c == '{') return parseObject(s, i, err);
        if (c == '[') return parseArray(s, i, err);
        if (c == '"') return Json::string(parseString(s, i, err));
        if (lit(s, i, "true")) return Json::boolean(true);
        if (lit(s, i, "false")) return Json::boolean(false);
        if (lit(s, i, "null")) return Json::null();
        if (c == '-' || std::isdigit((unsigned char)c)) return parseNumber(s, i, err);
        err = "unexpected character";
        return Json();
    }
    static Json parseObject(const std::string& s, size_t& i, const char*& err) {
        Json o = Json::object();
        ++i; // {
        skipWs(s, i);
        if (i < s.size() && s[i] == '}') { ++i; return o; }
        for (;;) {
            skipWs(s, i);
            if (i >= s.size() || s[i] != '"') { err = "expected key string"; return Json(); }
            std::string key = parseString(s, i, err);
            if (err) return Json();
            skipWs(s, i);
            if (i >= s.size() || s[i] != ':') { err = "expected ':'"; return Json(); }
            ++i;
            Json v = parseValue(s, i, err);
            if (err) return Json();
            o.set(key, std::move(v));
            skipWs(s, i);
            if (i < s.size() && s[i] == ',') { ++i; continue; }
            if (i < s.size() && s[i] == '}') { ++i; return o; }
            err = "expected ',' or '}'";
            return Json();
        }
    }
    static Json parseArray(const std::string& s, size_t& i, const char*& err) {
        Json a = Json::array();
        ++i; // [
        skipWs(s, i);
        if (i < s.size() && s[i] == ']') { ++i; return a; }
        for (;;) {
            Json v = parseValue(s, i, err);
            if (err) return Json();
            a.push(std::move(v));
            skipWs(s, i);
            if (i < s.size() && s[i] == ',') { ++i; continue; }
            if (i < s.size() && s[i] == ']') { ++i; return a; }
            err = "expected ',' or ']'";
            return Json();
        }
    }
    static std::string parseString(const std::string& s, size_t& i, const char*& err) {
        std::string out;
        ++i; // "
        while (i < s.size()) {
            const char c = s[i++];
            if (c == '"') return out;
            if (c == '\\') {
                if (i >= s.size()) { err = "bad escape"; return {}; }
                const char esc = s[i++];
                switch (esc) {
                case '"': out += '"'; break;
                case '\\': out += '\\'; break;
                case '/': out += '/'; break;
                case 'b': out += '\b'; break;
                case 'f': out += '\f'; break;
                case 'n': out += '\n'; break;
                case 'r': out += '\r'; break;
                case 't': out += '\t'; break;
                case 'u': {
                    if (i + 4 > s.size()) { err = "bad \\u escape"; return {}; }
                    unsigned code = 0;
                    for (int k = 0; k < 4; ++k) {
                        const char h = s[i++];
                        code <<= 4;
                        if (h >= '0' && h <= '9') code |= (unsigned)(h - '0');
                        else if (h >= 'a' && h <= 'f') code |= (unsigned)(h - 'a' + 10);
                        else if (h >= 'A' && h <= 'F') code |= (unsigned)(h - 'A' + 10);
                        else { err = "bad \\u hex"; return {}; }
                    }
                    // UTF-16 代理对：高代理 + 低代理 合并成一个码点（emoji 等）
                    if (code >= 0xD800 && code <= 0xDBFF) {
                        if (i + 6 <= s.size() && s[i] == '\\' && s[i + 1] == 'u') {
                            unsigned low = 0;
                            bool ok = true;
                            for (int k = 0; k < 4; ++k) {
                                const char h = s[i + 2 + k];
                                low <<= 4;
                                if (h >= '0' && h <= '9') low |= (unsigned)(h - '0');
                                else if (h >= 'a' && h <= 'f') low |= (unsigned)(h - 'a' + 10);
                                else if (h >= 'A' && h <= 'F') low |= (unsigned)(h - 'A' + 10);
                                else { ok = false; break; }
                            }
                            if (ok && low >= 0xDC00 && low <= 0xDFFF) {
                                i += 6;
                                code = 0x10000 + ((code - 0xD800) << 10) + (low - 0xDC00);
                            } else {
                                code = 0xFFFD; // 孤立高代理：替换字符，保证输出是合法 UTF-8
                            }
                        } else {
                            code = 0xFFFD;
                        }
                    } else if (code >= 0xDC00 && code <= 0xDFFF) {
                        code = 0xFFFD; // 孤立低代理
                    }
                    appendUtf8(out, code);
                    break;
                }
                default: err = "bad escape"; return {};
                }
            } else {
                out += c;
            }
        }
        err = "unterminated string";
        return {};
    }
    static void appendUtf8(std::string& out, unsigned code) {
        if (code < 0x80) out += (char)code;
        else if (code < 0x800) {
            out += (char)(0xC0 | (code >> 6));
            out += (char)(0x80 | (code & 0x3F));
        } else if (code < 0x10000) {
            out += (char)(0xE0 | (code >> 12));
            out += (char)(0x80 | ((code >> 6) & 0x3F));
            out += (char)(0x80 | (code & 0x3F));
        } else {
            out += (char)(0xF0 | (code >> 18));
            out += (char)(0x80 | ((code >> 12) & 0x3F));
            out += (char)(0x80 | ((code >> 6) & 0x3F));
            out += (char)(0x80 | (code & 0x3F));
        }
    }
    static Json parseNumber(const std::string& s, size_t& i, const char*& err) {
        size_t start = i;
        if (s[i] == '-') ++i;
        while (i < s.size() && (std::isdigit((unsigned char)s[i]) || s[i] == '.' ||
                                s[i] == 'e' || s[i] == 'E' || s[i] == '+' || s[i] == '-'))
            ++i;
        const std::string t = s.substr(start, i - start);
        char* end = nullptr;
        const double v = std::strtod(t.c_str(), &end);
        if (end == t.c_str() || *end != '\0') { err = "bad number"; return Json(); }
        return Json::number(v);
    }
    static std::string dumpNumber(double v) {
        if (std::isfinite(v) && v == std::floor(v) && std::fabs(v) < 1e15) {
            char buf[32];
            std::snprintf(buf, sizeof(buf), "%.0f", v);
            return buf;
        }
        char buf[40];
        std::snprintf(buf, sizeof(buf), "%.17g", v);
        return buf;
    }
    static void dumpStringTo(std::string& out, const std::string& s) {
        out += '"';
        for (unsigned char c : s) {
            switch (c) {
            case '"': out += "\\\""; break;
            case '\\': out += "\\\\"; break;
            case '\n': out += "\\n"; break;
            case '\r': out += "\\r"; break;
            case '\t': out += "\\t"; break;
            default:
                if (c < 0x20) {
                    char b[8];
                    std::snprintf(b, sizeof(b), "\\u%04x", c);
                    out += b;
                } else {
                    out += (char)c;
                }
            }
        }
        out += '"';
    }
    void dumpTo(std::string& out) const {
        switch (type) {
        case Null: out += "null"; break;
        case Bool: out += b ? "true" : "false"; break;
        case Number: out += dumpNumber(num); break;
        case String: dumpStringTo(out, str); break;
        case Array: {
            out += '[';
            for (size_t k = 0; k < arr.size(); ++k) {
                if (k) out += ',';
                arr[k].dumpTo(out);
            }
            out += ']';
            break;
        }
        case Object: {
            out += '{';
            for (size_t k = 0; k < obj.size(); ++k) {
                if (k) out += ',';
                dumpStringTo(out, obj[k].first);
                out += ':';
                obj[k].second.dumpTo(out);
            }
            out += '}';
            break;
        }
        }
    }
};

} // namespace jx
