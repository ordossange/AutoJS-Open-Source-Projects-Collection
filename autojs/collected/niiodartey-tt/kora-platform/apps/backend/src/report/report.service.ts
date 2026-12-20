import { Injectable, Logger } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import PDFDocument from 'pdfkit';
import { Parser } from 'json2csv';
import * as ExcelJS from 'exceljs';
import { Decimal } from '@prisma/client/runtime/library';
import { Prisma, Account, LedgerEntry } from '@prisma/client';

interface DateRange {
  startDate: Date;
  endDate: Date;
}

interface TransactionReport {
  date: Date;
  reference: string;
  description: string;
  accountName: string;
  debit: number;
  credit: number;
  balance: number;
}

interface AccountBalance {
  accountName: string;
  accountType: string;
  balance: number;
}

@Injectable()
export class ReportService {
  private readonly logger = new Logger(ReportService.name);

  constructor(private prisma: PrismaService) {}

  /**
   * Generate transaction report
   */
  async getTransactionReport(
    startDate: Date,
    endDate: Date,
  ): Promise<TransactionReport[]> {
    const transactions = await this.prisma.transaction.findMany({
      where: {
        createdAt: {
          gte: startDate,
          lte: endDate,
        },
      },
      include: {
        entries: {
          include: {
            account: true,
          },
        },
      },
      orderBy: { createdAt: 'asc' },
    });

    const report: TransactionReport[] = [];
    let runningBalance = 0;

    for (const txn of transactions) {
      for (const entry of txn.entries) {
        const debit = entry.entryType === 'DEBIT' ? Number(entry.amount) : 0;
        const credit = entry.entryType === 'CREDIT' ? Number(entry.amount) : 0;
        runningBalance += debit - credit;

        report.push({
          date: txn.createdAt,
          reference: txn.reference,
          description: txn.description,
          accountName: entry.account.name,
          debit,
          credit,
          balance: runningBalance,
        });
      }
    }

    return report;
  }

  /**
   * Generate account balances report
   */
  async getAccountBalances(date?: Date): Promise<AccountBalance[]> {
    // Define where clause based on date parameter
    const whereClause: Prisma.AccountWhereInput = date 
      ? { createdAt: { lte: date } }
      : {};

    const accounts = await this.prisma.account.findMany({
      where: whereClause,
      orderBy: { createdAt: 'desc' },
    });

    const accountsWithEntries = await Promise.all(
      accounts.map(async (account) => {
        const ledgerEntriesWhere: Prisma.LedgerEntryWhereInput = {
          accountId: account.id,
        };
        
        if (date) {
          ledgerEntriesWhere.createdAt = { lte: date };
        }

        const ledgerEntries = await this.prisma.ledgerEntry.findMany({
          where: ledgerEntriesWhere,
          orderBy: { createdAt: 'desc' },
        });
        
        return {
          ...account,
          ledgerEntries,
        };
      })
    );

    return accountsWithEntries.map((account) => {
      const balance = this.calculateAccountBalance(
        account.ledgerEntries,
        account.type,
      );

      return {
        accountName: account.name,
        accountType: account.type,
        balance: Number(balance),
      };
    });
  }

  /**
   * Generate trial balance
   */
  async getTrialBalance(date: Date) {
    const accounts = await this.getAccountBalances(date);

    let totalDebits = 0;
    let totalCredits = 0;

    const trialBalance = accounts.map((account) => {
      const isDebitNormal = ['ASSET', 'EXPENSE'].includes(account.accountType);
      const debit = isDebitNormal && account.balance > 0 ? account.balance : 0;
      const credit = !isDebitNormal && account.balance > 0 ? account.balance : 0;

      totalDebits += debit;
      totalCredits += credit;

      return {
        accountName: account.accountName,
        accountType: account.accountType,
        debit,
        credit,
      };
    });

    return {
      date,
      accounts: trialBalance,
      totalDebits,
      totalCredits,
      balanced: Math.abs(totalDebits - totalCredits) < 0.01,
    };
  }

  /**
   * Generate income statement
   */
  async getIncomeStatement(startDate: Date, endDate: Date) {
    const accounts = await this.prisma.account.findMany({
      where: {
        type: { in: ['REVENUE', 'EXPENSE'] },
      },
    });

    // Get ledger entries separately for each account
    const accountsWithEntries = await Promise.all(
      accounts.map(async (account) => {
        const ledgerEntries = await this.prisma.ledgerEntry.findMany({
          where: { 
            accountId: account.id,
            createdAt: {
              gte: startDate,
              lte: endDate,
            }
          },
          orderBy: { createdAt: 'desc' },
        });
        
        return {
          ...account,
          ledgerEntries,
        };
      })
    );

    let totalRevenue = 0;
    let totalExpenses = 0;

    const revenues: AccountBalance[] = [];
    const expenses: AccountBalance[] = [];

    for (const account of accountsWithEntries) {
      const balance = Number(
        this.calculateAccountBalance(account.ledgerEntries, account.type),
      );

      if (account.type === 'REVENUE') {
        revenues.push({
          accountName: account.name,
          accountType: account.type,
          balance,
        });
        totalRevenue += balance;
      } else if (account.type === 'EXPENSE') {
        expenses.push({
          accountName: account.name,
          accountType: account.type,
          balance,
        });
        totalExpenses += balance;
      }
    }

    const netIncome = totalRevenue - totalExpenses;

    return {
      period: { startDate, endDate },
      revenues,
      totalRevenue,
      expenses,
      totalExpenses,
      netIncome,
    };
  }

  /**
   * Generate balance sheet
   */
  async getBalanceSheet(date: Date) {
    const accounts = await this.getAccountBalances(date);

    const assets = accounts.filter((a) => a.accountType === 'ASSET');
    const liabilities = accounts.filter((a) => a.accountType === 'LIABILITY');
    const equity = accounts.filter((a) => a.accountType === 'EQUITY');

    const totalAssets = assets.reduce((sum, a) => sum + a.balance, 0);
    const totalLiabilities = liabilities.reduce((sum, a) => sum + a.balance, 0);
    const totalEquity = equity.reduce((sum, a) => sum + a.balance, 0);

    return {
      date,
      assets,
      totalAssets,
      liabilities,
      totalLiabilities,
      equity,
      totalEquity,
      balanced: Math.abs(totalAssets - (totalLiabilities + totalEquity)) < 0.01,
    };
  }

  /**
   * Generate monthly summary
   */
  async getMonthlySummary(month: number, year: number) {
    const startDate = new Date(year, month - 1, 1);
    const endDate = new Date(year, month, 0, 23, 59, 59);

    const [openingBalance, closingBalance, transactions, incomeStatement] =
      await Promise.all([
        this.getAccountBalances(startDate),
        this.getAccountBalances(endDate),
        this.getTransactionReport(startDate, endDate),
        this.getIncomeStatement(startDate, endDate),
      ]);

    const totalOpening = openingBalance
      .filter((a) => a.accountType === 'ASSET')
      .reduce((sum, a) => sum + a.balance, 0);

    const totalClosing = closingBalance
      .filter((a) => a.accountType === 'ASSET')
      .reduce((sum, a) => sum + a.balance, 0);

    return {
      month,
      year,
      period: { startDate, endDate },
      openingBalance: totalOpening,
      closingBalance: totalClosing,
      netChange: totalClosing - totalOpening,
      transactionCount: transactions.length,
      revenue: incomeStatement.totalRevenue,
      expenses: incomeStatement.totalExpenses,
      netIncome: incomeStatement.netIncome,
    };
  }

  /**
   * Export to CSV
   */
  exportToCSV(data: any[], fields: string[]): string {
    const parser = new Parser({ fields });
    return parser.parse(data);
  }

  /**
   * Export to Excel
   */
  async exportToExcel(
    data: any[],
    sheetName: string,
    columns: { header: string; key: string; width?: number }[],
  ): Promise<Buffer> {
    const workbook = new ExcelJS.Workbook();
    const worksheet = workbook.addWorksheet(sheetName);

    worksheet.columns = columns;

    // Add rows
    worksheet.addRows(data);

    // Style header
    worksheet.getRow(1).font = { bold: true };
    worksheet.getRow(1).fill = {
      type: 'pattern',
      pattern: 'solid',
      fgColor: { argb: 'FFE0E0E0' },
    };

    // Auto-fit columns
    worksheet.columns.forEach((column) => {
      if (!column.width) {
        column.width = 15;
      }
    });

    const buffer = await workbook.xlsx.writeBuffer();
    return Buffer.from(buffer);
  }

  /**
   * Export to PDF
   */
  async exportToPDF(
    title: string,
    data: any[],
    columns: string[],
  ): Promise<Buffer> {
    return new Promise((resolve, reject) => {
      const doc = new PDFDocument({ margin: 50 });
      const chunks: Buffer[] = [];

      doc.on('data', (chunk) => chunks.push(chunk));
      doc.on('end', () => resolve(Buffer.concat(chunks)));
      doc.on('error', reject);

      // Header
      doc.fontSize(20).text(title, { align: 'center' });
      doc.moveDown();
      doc.fontSize(10).text(`Generated: ${new Date().toISOString()}`, {
        align: 'center',
      });
      doc.moveDown(2);

      // Table
      const startY = doc.y;
      const colWidth = 500 / columns.length;

      // Header row
      doc.fontSize(10).font('Helvetica-Bold');
      columns.forEach((col, i) => {
        doc.text(col, 50 + i * colWidth, startY, {
          width: colWidth,
          align: 'left',
        });
      });
      doc.moveDown();

      // Data rows
      doc.font('Helvetica').fontSize(9);
      data.forEach((row) => {
        const y = doc.y;
        columns.forEach((col, i) => {
          const value = row[col] || '';
          doc.text(String(value), 50 + i * colWidth, y, {
            width: colWidth,
            align: 'left',
          });
        });
        doc.moveDown(0.5);
      });

      doc.end();
    });
  }

  /**
   * Calculate account balance from entries
   */
  private calculateAccountBalance(entries: any[], accountType: string): Decimal {
    let balance = new Decimal(0);

    for (const entry of entries) {
      const amount = new Decimal(entry.amount);
      if (accountType === 'ASSET' || accountType === 'EXPENSE') {
        balance = entry.entryType === 'DEBIT' ? balance.plus(amount) : balance.minus(amount);
      } else {
        balance = entry.entryType === 'CREDIT' ? balance.plus(amount) : balance.minus(amount);
      }
    }

    return balance;
  }
}