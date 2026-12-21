#!/usr/bin/env node
'use strict';
/*
 * 一次性对账更正:PGPay(merchant_id=3)代付订单中「我方 success、下游无记录」的 150 笔,
 * 冲正为 failed 并把 amount+fee 退回商户可用余额。
 *
 * 复用与后台「回冲」端点 (POST /api/admin/tasks/:id/reverse) 完全相同的账本逻辑
 * (ledger.payoutReversal),按任务幂等(payout_reversal 的 uk_ref):已回冲过的会被
 * ER_DUP_ENTRY 拦截并跳过,可安全重跑。仅对当前仍为 success 的订单生效。
 *
 * 用法:
 *   node backend/scripts/reverse-pgpay-unmatched.js            # dry-run,只报告不改库
 *   node backend/scripts/reverse-pgpay-unmatched.js --commit   # 真正执行
 *
 * 说明:不发商户回调 / Telegram(下游本就没有这些单,避免噪音);只做内部状态冲正+退款。
 */

// 显式从 backend/.env 加载(dotenv 不覆盖已存在的 env),这样无论从哪个目录运行都能拿到 DB 账密。
require('dotenv').config({ path: require('path').join(__dirname, '..', '.env') });
const db = require('../src/config/db');
const ledger = require('../src/services/ledger.service');
const { writeTaskLog } = require('../src/services/taskLogService');

const MERCHANT_ID = 3;
const ENVIRONMENT = 'live';
const REMARK = '对账更正:下游无记录,冲正为失败并退回商户余额';
const COMMIT = process.argv.includes('--commit');

const ORDER_NOS = [
  'O20260626153115032WEE',
  'O20260706121705GXBMXU',
  'O202607061231006VOODE',
  'O20260706142310VVSI58',
  'O202607061501144BHZYN',
  'O20260707100401JPYH1V',
  'O20260707102207MSLY8Y',
  'O20260707111525YY3N6J',
  'O2026070712110582FAF5',
  'O202607071224225RXVUW',
  'O20260707122954T5EIU5',
  'O2026070712543552KR3L',
  'O20260707125713EW45L6',
  'O20260707131350PFUXLN',
  'O20260707135110LYB6HP',
  'O20260707141824XFEFGZ',
  'O20260707144055HNDZ7W',
  'O20260707145341PKF7Z1',
  'O20260707145353V4TGIT',
  'O202607071458223BSC5O',
  'O20260707151025CYLURN',
  'O20260707152323SQ4UGP',
  'O2026070715261206X7WZ',
  'O202607071530504R3I3F',
  'O20260707153147ACMYMB',
  'O202607071534003ZAKEM',
  'O20260707153403H392QY',
  'O20260707155416M6Y37S',
  'O20260707160044QNOYBM',
  'O20260708100038GWS1Y5',
  'O202607081001301469Q6',
  'O202607081003153U34XL',
  'O2026070810035620GW5Y',
  'O20260708101323F3PE47',
  'O202607081015223AD3I2',
  'O20260708102518UM5ZRS',
  'O2026070810413083CM4C',
  'O20260708104656TNKAQM',
  'O202607081049525HI5AL',
  'O202607081058050VZL8M',
  'O202607081100479VWJI7',
  'O20260708111428450QNN',
  'O2026070811321318BJT1',
  'O20260708114724O02WCM',
  'O20260708120419TE7TLZ',
  'O20260708120531L2N46I',
  'O20260708120619G6DCQE',
  'O20260708121016IPEX95',
  'O20260708121541UVM77B',
  'O20260708121651NBR334',
  'O20260708122059UJXMEE',
  'O20260708122311GCD3OW',
  'O20260708123028H0EG2W',
  'O20260708124409IQKJLQ',
  'O20260708125115PBXQBB',
  'O20260708125601LNNNLT',
  'O20260708130635ZI44L4',
  'O20260708132443X0XYBT',
  'O20260708132859ONU6ZN',
  'O20260708134645H4FD68',
  'O20260708134920IQ8LPO',
  'O20260708135819FC47RL',
  'O20260708140205QJLC1B',
  'O20260709101114LYDEVL',
  'O20260709102025TYSXQB',
  'O20260709102123HKMB3L',
  'O20260709103240RX5HZO',
  'O20260709103631SSA7E6',
  'O202607091053545GXNKL',
  'O202607091110122L37JZ',
  'O202607091112015ZCY0X',
  'O20260709111228PCMNUY',
  'O2026070911165928TDND',
  'O20260709113642Q2HUFW',
  'O202607091138098EK3KE',
  'O20260709114720TAF5W6',
  'O20260709114926XOTYXA',
  'O202607091213309OMPDW',
  'O20260709121757BWUBUU',
  'O20260709122308JUOWQ9',
  'O202607091224363V32G1',
  'O20260709122527VSONYG',
  'O20260709122640DNPI94',
  'O20260709122726L9UURS',
  'O202607091245343YMQ13',
  'O20260709125527A5D12T',
  'O20260709125552N15MZS',
  'O20260710100948P1ZMGJ',
  'O20260710101548M5RZC5',
  'O202607101017252AAO9R',
  'O20260710102126P1NOC8',
  'O202607101024134VQNNU',
  'O20260710103237EBLU0A',
  'O20260710104415CY109Q',
  'O20260710104607GOI2AI',
  'O2026071010524947RHFS',
  'O20260710110232QCN63C',
  'O20260710110929AIABC7',
  'O20260710110946V3818Q',
  'O202607101112047NI2QI',
  'O20260710111347OIIPEE',
  'O2026071011140395JYD4',
  'O202607101129506KRLF8',
  'O20260710113101AMDBS7',
  'O20260710113157MD6EMS',
  'O202607101150482LHKO7',
  'O20260710120024CR6ECJ',
  'O20260710120728VCRO73',
  'O20260710121017JY5BLQ',
  'O20260710121407D5M2VT',
  'O20260710122149E53BKH',
  'O20260710122155OQM4LG',
  'O20260710122329XSBZW7',
  'O2026071012265849P4GQ',
  'O2026071012271735AVII',
  'O202607101232193UUUHG',
  'O20260710123310I0QAWO',
  'O20260710125134SN5IIP',
  'O20260710125559HOHIFD',
  'O202607101313157H6MTZ',
  'O20260710133329RGDJSV',
  'O20260710133501HJ5T96',
  'O20260710134401XSBJBR',
  'O202607101348255NJM4Y',
  'O20260710135209QM76F4',
  'O20260710135530CS5JX2',
  'O20260710135911UF17FB',
  'O20260710135926JAMSP1',
  'O20260710140028BROYK4',
  'O2026071014032557T4KQ',
  'O20260710140422A08Z7B',
  'O20260710140425DESBF6',
  'O20260710140805IP4ODT',
  'O20260710141251GWD2PZ',
  'O202607101414319DBV7H',
  'O20260710142045W6GX39',
  'O20260710143135SPOP0C',
  'O20260710145202LVDU5L',
  'O20260710145312VYWTSQ',
  'O20260710145330CDB32E',
  'O20260710150059ZIPJY1',
  'O20260710150135EVRAB2',
  'O20260710152523T3WXAR',
  'O20260710154042V64N5K',
  'O20260710154051DL4CD2',
  'O20260710154143FXRW45',
  'O20260710154251S71A1F',
  'O202607101555255F9RWT',
  'O202607111054325KOJ1K',
  'O20260821214928R6LQYY',
];

async function main() {
  console.log(`[reverse-pgpay] ${COMMIT ? '*** COMMIT 模式:将真正改库 ***' : 'DRY-RUN(不改库,加 --commit 才执行)'}`);
  console.log(`[reverse-pgpay] 目标订单 ${ORDER_NOS.length} 笔  merchant_id=${MERCHANT_ID} env=${ENVIRONMENT}`);

  let reversed = 0, refundTotal = 0, notSuccess = 0, notFound = 0, already = 0, failed = 0;
  const skippedDetail = [];

  for (const orderNo of ORDER_NOS) {
    const conn = await db.getConnection();
    try {
      await conn.beginTransaction();
      const [[task]] = await conn.execute(
        `SELECT id, task_no, merchant_id, currency, amount, fee, status
           FROM gateway_payout_tasks
          WHERE merchant_order_no=? AND merchant_id=? AND environment=?
          ORDER BY id ASC LIMIT 1 FOR UPDATE`,
        [orderNo, MERCHANT_ID, ENVIRONMENT]
      );
      if (!task) { notFound++; skippedDetail.push(`${orderNo}\tNOT_FOUND`); await conn.rollback(); conn.release(); continue; }
      if (task.status !== 'success') { notSuccess++; skippedDetail.push(`${orderNo}\tstatus=${task.status}(跳过)`); await conn.rollback(); conn.release(); continue; }

      const total = Number(task.amount) + Number(task.fee || 0);

      if (!COMMIT) {
        // dry-run:只统计,不改
        reversed++; refundTotal += total;
        await conn.rollback(); conn.release();
        continue;
      }

      await conn.execute(
        `UPDATE gateway_payout_tasks
            SET status='failed', result_message=?, finished_at=NOW(),
                lock_version=lock_version+1, updated_at=NOW()
          WHERE id=?`,
        [REMARK, task.id]
      );
      await ledger.payoutReversal(conn, {
        merchantId: task.merchant_id, currency: task.currency || 'PHP',
        totalDeduct: total, refId: task.id, refNo: task.task_no,
        remark: `代付回冲(对账更正) ${task.task_no}`,
      });
      await writeTaskLog(conn, task.id, 'status_reversed',
        `${REMARK}:退回 ${total} 到商户可用余额`, null, 'system', null);
      await conn.commit();
      conn.release();
      reversed++; refundTotal += total;
    } catch (err) {
      try { await conn.rollback(); } catch (_) {}
      conn.release();
      if (err && err.code === 'ER_DUP_ENTRY') { already++; skippedDetail.push(`${orderNo}\t已回冲过(跳过)`); }
      else { failed++; skippedDetail.push(`${orderNo}\tERROR:${err.message}`); }
    }
  }

  console.log('\n======== 结果 ========');
  console.log(`${COMMIT ? '已冲正+退款' : '将冲正+退款(dry-run)'}: ${reversed} 笔  合计退回商户 ₱${refundTotal.toFixed(2)}`);
  console.log(`跳过·非success   : ${notSuccess}`);
  console.log(`跳过·已回冲过     : ${already}`);
  console.log(`跳过·订单未找到   : ${notFound}`);
  console.log(`错误             : ${failed}`);
  if (skippedDetail.length) {
    console.log('\n--- 跳过/错误明细(前30)---');
    console.log(skippedDetail.slice(0, 30).join('\n'));
  }
  if (!COMMIT) console.log('\n👉 确认无误后,加 --commit 真正执行。');
  await db.end && db.end().catch(() => {});
  process.exit(0);
}

main().catch(e => { console.error('[reverse-pgpay] fatal:', e.message); process.exit(1); });
