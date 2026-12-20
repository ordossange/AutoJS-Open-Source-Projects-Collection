import type { Tick, Digit, MarketSymbol } from './derivTypes';
import { extractDigit } from './analysis';

type ReqId = number;

interface PendingRequest {
  resolve: (data: any) => void;
  reject: (err: Error) => void;
  msg_type: string;
}

type TickHandler = (symbol: MarketSymbol, tick: Tick) => void;
type StatusHandler = (status: ConnectionStatus) => void;
type BalanceHandler = (balance: number, currency: string) => void;
type ContractSettlementHandler = (result: ContractSettlement) => void;

export type ConnectionStatus =
  | 'disconnected'
  | 'connecting'
  | 'connected'
  | 'authorizing'
  | 'authorized'
  | 'error';

export interface TradeResult {
  success: boolean;
  referenceId?: string;
  error?: string;
  contractId?: number;
  buyPrice?: number;
}

export interface ContractSettlement {
  contractId: number;
  isSold: boolean;
  status: 'won' | 'lost' | 'open';
  profit: number;
}

const DERIV_WS_URL = 'wss://ws.derivws.com/websockets/v3?app_id=1089';

class DerivAPI {
  private ws: WebSocket | null = null;
  private reqId: ReqId = 0;
  private pending: Map<ReqId, PendingRequest> = new Map();
  private tickHandlers: Map<MarketSymbol, Set<TickHandler>> = new Map();
  private statusHandlers: Set<StatusHandler> = new Set();
  private balanceHandler: BalanceHandler | null = null;
  private settlementHandlers: Set<ContractSettlementHandler> = new Set();
  private status: ConnectionStatus = 'disconnected';
  private authToken: string | null = null;
  private subscribedSymbols: Set<MarketSymbol> = new Set();
  private subIdToSymbol: Map<string, MarketSymbol> = new Map();
  private pipSizes: Map<MarketSymbol, number> = new Map([
    ['R_10', 3], ['R_25', 3], ['R_50', 4], ['R_75', 4], ['R_100', 2],
    ['BOOM_500', 2], ['BOOM_1000', 0], ['CRASH_500', 2], ['CRASH_1000', 0],
    ['stpRNG', 4], ['1HZ10', 2], ['1HZ25', 2], ['1HZ50', 2], ['1HZ75', 2], ['1HZ100', 2],
  ]);
  private reconnectTimer: ReturnType<typeof setTimeout> | null = null;

  getStatus(): ConnectionStatus { return this.status; }

  setAuthToken(token: string | null) { this.authToken = token; }

  onTick(symbol: MarketSymbol, handler: TickHandler) {
    if (!this.tickHandlers.has(symbol)) this.tickHandlers.set(symbol, new Set());
    this.tickHandlers.get(symbol)!.add(handler);
    return () => this.tickHandlers.get(symbol)?.delete(handler);
  }

  onStatus(handler: StatusHandler) {
    this.statusHandlers.add(handler);
    handler(this.status);
    return () => this.statusHandlers.delete(handler);
  }

  onBalance(handler: BalanceHandler) { this.balanceHandler = handler; }

  onContractSettlement(handler: ContractSettlementHandler) {
    this.settlementHandlers.add(handler);
    return () => this.settlementHandlers.delete(handler);
  }

  private setStatus(s: ConnectionStatus) {
    this.status = s;
    this.statusHandlers.forEach((h) => h(s));
  }

  connect() {
    if (this.ws && (this.ws.readyState === WebSocket.OPEN || this.ws.readyState === WebSocket.CONNECTING)) return;
    this.setStatus('connecting');
    this.ws = new WebSocket(DERIV_WS_URL);
    this.ws.onopen = () => {
      this.setStatus('connected');
      if (this.authToken) this.authorize();
      this.subscribedSymbols.forEach((s) => this.subscribeRaw(s));
    };
    this.ws.onmessage = (ev) => this.handleMessage(ev.data);
    this.ws.onclose = () => {
      this.setStatus('disconnected');
      if (this.reconnectTimer) clearTimeout(this.reconnectTimer);
      this.reconnectTimer = setTimeout(() => this.connect(), 2000);
    };
    this.ws.onerror = () => this.setStatus('error');
  }

  private waitConnected(): Promise<void> {
    if (this.ws && this.ws.readyState === WebSocket.OPEN) return Promise.resolve();
    return new Promise((resolve) => {
      const check = () => {
        if (this.ws && this.ws.readyState === WebSocket.OPEN) resolve();
        else setTimeout(check, 100);
      };
      check();
    });
  }

  private async handleMessage(data: string) {
    let msg: any;
    try { msg = JSON.parse(data); } catch { return; }

    if (msg.req_id && this.pending.has(msg.req_id)) {
      const p = this.pending.get(msg.req_id)!;
      if (msg.msg_type === p.msg_type || msg.error) {
        if (msg.error) p.reject(new Error(msg.error.message));
        else p.resolve(msg);
        this.pending.delete(msg.req_id);
      }
      return;
    }

    if (msg.msg_type === 'tick') {
      const subId = msg.subscription?.id;
      const symbol = subId ? this.subIdToSymbol.get(subId) : null;
      if (!symbol && msg.echo_req?.ticks) {
        const sym = msg.echo_req.ticks as MarketSymbol;
        if (subId) this.subIdToSymbol.set(subId, sym);
        if (msg.tick) this.dispatchTick(sym, msg.tick);
        return;
      }
      if (symbol && msg.tick) this.dispatchTick(symbol, msg.tick);
      return;
    }

    if (msg.msg_type === 'balance' && this.balanceHandler) {
      this.balanceHandler(parseFloat(msg.balance.balance), msg.balance.currency);
      return;
    }

    if (msg.msg_type === 'proposal_open_contract') {
      const c = msg.proposal_open_contract;
      if (!c) return;
      const isSold = c.is_sold === 1 || c.is_sold === true;
      const status: 'won' | 'lost' | 'open' = isSold
        ? (c.status === 'won' ? 'won' : 'lost')
        : 'open';
      const profit = parseFloat(c.profit ?? '0');
      this.settlementHandlers.forEach((h) => h({
        contractId: c.contract_id,
        isSold,
        status,
        profit,
      }));
      return;
    }
  }

  private dispatchTick(symbol: MarketSymbol, rawTick: any) {
    const pipSize = this.pipSizes.get(symbol) ?? 2;
    const quote = parseFloat(rawTick.quote);
    const tick: Tick = {
      epoch: rawTick.epoch,
      quote,
      pip_size: pipSize,
      digit: extractDigit(quote, pipSize),
    };
    this.tickHandlers.get(symbol)?.forEach((h) => h(symbol, tick));
  }

  private send<T = any>(payload: any, msg_type: string): Promise<T> {
    return new Promise((resolve, reject) => {
      if (!this.ws || this.ws.readyState !== WebSocket.OPEN) {
        reject(new Error('WebSocket not connected'));
        return;
      }
      const id = ++this.reqId;
      this.pending.set(id, { resolve, reject, msg_type });
      this.ws.send(JSON.stringify({ ...payload, req_id: id }));
    });
  }

  private async authorize() {
    if (!this.authToken) return;
    this.setStatus('authorizing');
    try {
      await this.send({ authorize: this.authToken }, 'authorize');
      this.setStatus('authorized');
      this.getBalance();
    } catch {
      this.setStatus('error');
    }
  }

  async getBalance() {
    return this.send({ balance: 1, subscribe: 1 }, 'balance');
  }

  async getTicksHistory(symbol: MarketSymbol, count: number = 1000): Promise<Tick[]> {
    await this.waitConnected();
    const res = await this.send({
      ticks_history: symbol,
      count,
      end: 'latest',
      style: 'ticks',
    }, 'ticks_history');
    const pipSize = this.pipSizes.get(symbol) ?? 2;
    const prices: string[] = res.history?.prices || [];
    const epochs: number[] = res.history?.times || [];
    return prices.map((p, i) => {
      const q = parseFloat(p);
      return { epoch: epochs[i], quote: q, pip_size: pipSize, digit: extractDigit(q, pipSize) };
    });
  }

  subscribeTicks(symbol: MarketSymbol) {
    this.subscribedSymbols.add(symbol);
    if (this.ws?.readyState === WebSocket.OPEN) this.subscribeRaw(symbol);
  }

  private subscribeRaw(symbol: MarketSymbol) {
    this.waitConnected().then(() => {
      this.send({ ticks: symbol, subscribe: 1 }, 'tick').then((res: any) => {
      const subId = res.subscription?.id;
        if (subId) this.subIdToSymbol.set(subId, symbol);
      }).catch(() => {});
    });
  }

  unsubscribeTicks(symbol: MarketSymbol) {
    this.subscribedSymbols.delete(symbol);
    this.send({ forget_all: 'ticks' }, 'forget_all').catch(() => {});
  }

  async buyContract(params: {
    contractType: string;
    symbol: MarketSymbol;
    stake: number;
    duration: number;
    digit?: Digit | null;
  }): Promise<TradeResult> {
    if (this.status !== 'authorized') {
      return { success: false, error: 'Not authorized. Login required.' };
    }
    try {
      const proposal: any = {
        proposal: 1,
        amount: params.stake,
        basis: 'stake',
        contract_type: params.contractType,
        currency: 'USD',
        duration: params.duration,
        duration_unit: 't',
        symbol: params.symbol,
      };
      if (params.digit !== null && params.digit !== undefined) {
        proposal.barrier = String(params.digit);
      }
      const propRes = await this.send(proposal, 'proposal');
      const proposalId = propRes.proposal?.id;
      if (!proposalId) return { success: false, error: 'No proposal id' };
      const buyRes = await this.send({ buy: proposalId, price: params.stake, subscribe: 1 }, 'buy');
      const contractId = buyRes.buy?.contract_id;
      return {
        success: true,
        referenceId: contractId?.toString(),
        contractId,
        buyPrice: parseFloat(buyRes.buy?.buy_price || '0'),
      };
    } catch (e: any) {
      return { success: false, error: e.message };
    }
  }

  disconnect() {
    if (this.reconnectTimer) clearTimeout(this.reconnectTimer);
    this.ws?.close();
    this.ws = null;
    this.setStatus('disconnected');
  }
}

export const derivAPI = new DerivAPI();
