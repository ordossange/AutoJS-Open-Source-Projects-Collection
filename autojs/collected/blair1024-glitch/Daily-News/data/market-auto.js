/**
 * market-auto.js — 由 GitHub Actions 自動產生，請勿手動編輯。
 * 產生器：scripts/fetch-tw-market.mjs
 *
 * 這個檔案是給每日 dashboard 更新流程讀的中繼資料，不會被 index.html 載入。
 * ok:false 代表該欄位當天抓不到，error 說明原因——請據實標註，不要沿用舊值。
 */
window.MARKET_AUTO = {
  "fetchedAt": "2026-12-19T01:54:50.853Z",
  "tradeDate": "20261218",
  "marketOpen": true,
  "okCount": 5,
  "totalCount": 5,
  "items": {
    "marginTwse": {
      "ok": true,
      "source": "TWSE MI_MARGN",
      "value": {
        "date": "20261218",
        "financingAmountYi": {
          "prevBalance": 4245.27,
          "balance": 4219.64,
          "change": -25.63,
          "raw": [
            "融資金額(仟元)",
            "22,555,592",
            "24,050,594",
            "1,067,139",
            "424,526,530",
            "421,964,389"
          ]
        },
        "shortSellingAmountYi": null,
        "financingUnits": {
          "prevBalance": 8530791,
          "balance": 8473853,
          "change": -56938,
          "raw": [
            "融資(交易單位)",
            "337,843",
            "380,785",
            "13,996",
            "8,530,791",
            "8,473,853"
          ]
        },
        "shortSellingUnits": {
          "prevBalance": 186581,
          "balance": 187985,
          "change": 1404,
          "raw": [
            "融券(交易單位)",
            "20,817",
            "29,688",
            "7,467",
            "186,581",
            "187,985"
          ]
        },
        "summaryLabels": [
          "融資(交易單位)",
          "融券(交易單位)",
          "融資金額(仟元)"
        ]
      }
    },
    "instTwse": {
      "ok": true,
      "source": "TWSE BFI82U",
      "value": {
        "date": "20261218",
        "unit": "億元",
        "foreign": 207.71,
        "investmentTrust": -10.82,
        "dealer": 17.81,
        "dealerSelf": 29.38,
        "dealerHedge": -11.57,
        "total": 214.7,
        "checksum": 214.7,
        "checksumDelta": 0,
        "unitNames": [
          "自營商(自行買賣)",
          "自營商(避險)",
          "投信",
          "外資及陸資(不含外資自營商)",
          "外資自營商",
          "合計"
        ]
      }
    },
    "dailyMarket": {
      "ok": true,
      "source": "TWSE FMTQIK",
      "value": {
        "date": "20261218",
        "requestedDate": "20261218",
        "matchedRequest": true,
        "rocDate": "115/12/18",
        "turnoverYi": 10597.04,
        "taiexClose": 38437.38,
        "taiexChange": 170.15
      }
    },
    "otcTpex": {
      "ok": true,
      "source": "TPEx OpenAPI",
      "value": {
        "date": "20261218",
        "index": {
          "close": 300.16,
          "source": "TWSE MIS getStockInfo（otc_o00.tw）",
          "field": "z",
          "misDate": "20261218",
          "open": 306.4,
          "high": 312.25,
          "low": 296.4,
          "prevClose": 303.62,
          "name": "櫃買指數"
        },
        "indexCross": {
          "taiexFromMis": 38437.38,
          "field": "z",
          "misDate": "20261218"
        },
        "turnoverYi": 1951.75,
        "quoteCount": 13675
      }
    },
    "txfTaifex": {
      "ok": true,
      "source": "TAIFEX futDataDown",
      "value": {
        "date": "20261218",
        "contractMonth": "202701",
        "close": 38757,
        "change": 220,
        "volume": 71265,
        "openInterest": 123886,
        "session": "一般",
        "rowCount": 23,
        "header": [
          "交易日期",
          "契約",
          "到期月份(週別)",
          "開盤價",
          "最高價",
          "最低價",
          "收盤價",
          "漲跌價",
          "漲跌%",
          "成交量",
          "結算價",
          "未沖銷契約數",
          "最後最佳買價",
          "最後最佳賣價",
          "歷史最高價",
          "歷史最低價",
          "是否因訊息面暫停交易",
          "交易時段",
          "價差對單式委託成交量"
        ]
      }
    }
  }
};
