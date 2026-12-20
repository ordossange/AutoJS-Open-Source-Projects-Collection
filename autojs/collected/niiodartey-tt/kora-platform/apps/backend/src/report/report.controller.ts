import {
  Controller,
  Get,
  Query,
  UseGuards,
  HttpCode,
  HttpStatus,
  Res,
  BadRequestException,
} from '@nestjs/common';
import { Response } from 'express';
import { ReportService } from './report.service';
import { JwtAuthGuard } from '../auth/guards/jwt-auth.guard';
import { RolesGuard } from '../auth/guards/roles.guard';
import { Roles } from '../auth/decorators/roles.decorator';

@Controller('admin/reports')
@UseGuards(JwtAuthGuard, RolesGuard)
@Roles('ADMIN', 'SUPER_ADMIN')
export class ReportController {
  constructor(private reportService: ReportService) {}

  /**
   * Get transaction report
   * GET /admin/reports/transactions?startDate=2025-11-01&endDate=2025-11-30&format=json
   */
  @Get('transactions')
  @HttpCode(HttpStatus.OK)
  async getTransactions(
    @Query('startDate') startDate: string,
    @Query('endDate') endDate: string,
    @Query('format') format: string = 'json',
    @Res() res: Response,
  ) {
    if (!startDate || !endDate) {
      throw new BadRequestException('startDate and endDate are required');
    }

    const start = new Date(startDate);
    const end = new Date(endDate);

    const data = await this.reportService.getTransactionReport(start, end);

    return this.exportData(res, data, format, 'transactions', [
      'date',
      'reference',
      'description',
      'accountName',
      'debit',
      'credit',
      'balance',
    ]);
  }

  /**
   * Get account balances
   * GET /admin/reports/account-balances?date=2025-11-30&format=csv
   */
  @Get('account-balances')
  @HttpCode(HttpStatus.OK)
  async getAccountBalances(
    @Query('date') date?: string,
    @Query('format') format: string = 'json',
    @Res() res?: Response,
  ) {
    const balanceDate = date ? new Date(date) : new Date();
    const data = await this.reportService.getAccountBalances(balanceDate);

    return this.exportData(res, data, format, 'account-balances', [
      'accountName',
      'accountType',
      'balance',
    ]);
  }

  /**
   * Get trial balance
   * GET /admin/reports/trial-balance?date=2025-11-30&format=pdf
   */
  @Get('trial-balance')
  @HttpCode(HttpStatus.OK)
  async getTrialBalance(
    @Query('date') date?: string,
    @Query('format') format: string = 'json',
    @Res() res?: Response,
  ) {
    const balanceDate = date ? new Date(date) : new Date();
    const data = await this.reportService.getTrialBalance(balanceDate);

    if (format === 'json') {
      return res.json(data);
    }

    return this.exportData(res, data.accounts, format, 'trial-balance', [
      'accountName',
      'accountType',
      'debit',
      'credit',
    ]);
  }

  /**
   * Get income statement
   * GET /admin/reports/income-statement?startDate=2025-11-01&endDate=2025-11-30&format=excel
   */
  @Get('income-statement')
  @HttpCode(HttpStatus.OK)
  async getIncomeStatement(
    @Query('startDate') startDate: string,
    @Query('endDate') endDate: string,
    @Query('format') format: string = 'json',
    @Res() res?: Response,
  ) {
    if (!startDate || !endDate) {
      throw new BadRequestException('startDate and endDate are required');
    }

    const start = new Date(startDate);
    const end = new Date(endDate);

    const data = await this.reportService.getIncomeStatement(start, end);

    if (format === 'json') {
      return res.json(data);
    }

    // Flatten for export
    const flatData = [
      ...data.revenues.map((r) => ({ ...r, category: 'Revenue' })),
      ...data.expenses.map((e) => ({ ...e, category: 'Expense' })),
      {
        accountName: 'TOTAL REVENUE',
        category: 'Summary',
        balance: data.totalRevenue,
      },
      {
        accountName: 'TOTAL EXPENSES',
        category: 'Summary',
        balance: data.totalExpenses,
      },
      {
        accountName: 'NET INCOME',
        category: 'Summary',
        balance: data.netIncome,
      },
    ];

    return this.exportData(res, flatData, format, 'income-statement', [
      'category',
      'accountName',
      'balance',
    ]);
  }

  /**
   * Get balance sheet
   * GET /admin/reports/balance-sheet?date=2025-11-30&format=pdf
   */
  @Get('balance-sheet')
  @HttpCode(HttpStatus.OK)
  async getBalanceSheet(
    @Query('date') date?: string,
    @Query('format') format: string = 'json',
    @Res() res?: Response,
  ) {
    const balanceDate = date ? new Date(date) : new Date();
    const data = await this.reportService.getBalanceSheet(balanceDate);

    if (format === 'json') {
      return res.json(data);
    }

    // Flatten for export
    const flatData = [
      ...data.assets.map((a) => ({ ...a, section: 'Assets' })),
      { accountName: 'TOTAL ASSETS', section: 'Assets', balance: data.totalAssets },
      ...data.liabilities.map((l) => ({ ...l, section: 'Liabilities' })),
      { accountName: 'TOTAL LIABILITIES', section: 'Liabilities', balance: data.totalLiabilities },
      ...data.equity.map((e) => ({ ...e, section: 'Equity' })),
      { accountName: 'TOTAL EQUITY', section: 'Equity', balance: data.totalEquity },
    ];

    return this.exportData(res, flatData, format, 'balance-sheet', [
      'section',
      'accountName',
      'balance',
    ]);
  }

  /**
   * Get monthly summary
   * GET /admin/reports/monthly-summary?month=11&year=2025&format=json
   */
  @Get('monthly-summary')
  @HttpCode(HttpStatus.OK)
  async getMonthlySummary(
    @Query('month') month: string,
    @Query('year') year: string,
    @Query('format') format: string = 'json',
    @Res() res?: Response,
  ) {
    if (!month || !year) {
      throw new BadRequestException('month and year are required');
    }

    const data = await this.reportService.getMonthlySummary(
      parseInt(month),
      parseInt(year),
    );

    if (format === 'json') {
      return res.json(data);
    }

    // Convert to flat format for export
    const flatData = [
      { metric: 'Opening Balance', value: data.openingBalance },
      { metric: 'Closing Balance', value: data.closingBalance },
      { metric: 'Net Change', value: data.netChange },
      { metric: 'Transaction Count', value: data.transactionCount },
      { metric: 'Revenue', value: data.revenue },
      { metric: 'Expenses', value: data.expenses },
      { metric: 'Net Income', value: data.netIncome },
    ];

    return this.exportData(res, flatData, format, 'monthly-summary', [
      'metric',
      'value',
    ]);
  }

  /**
   * Helper: Export data in requested format
   */
  private async exportData(
    res: Response,
    data: any[],
    format: string,
    filename: string,
    columns: string[],
  ) {
    const timestamp = new Date().toISOString().split('T')[0];

    switch (format) {
      case 'csv':
        const csv = this.reportService.exportToCSV(data, columns);
        res.setHeader('Content-Type', 'text/csv');
        res.setHeader(
          'Content-Disposition',
          `attachment; filename="${filename}-${timestamp}.csv"`,
        );
        return res.send(csv);

      case 'excel':
        const excel = await this.reportService.exportToExcel(
          data,
          filename,
          columns.map((col) => ({ header: col, key: col })),
        );
        res.setHeader(
          'Content-Type',
          'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet',
        );
        res.setHeader(
          'Content-Disposition',
          `attachment; filename="${filename}-${timestamp}.xlsx"`,
        );
        return res.send(excel);

      case 'pdf':
        const pdf = await this.reportService.exportToPDF(
          filename.replace(/-/g, ' ').toUpperCase(),
          data,
          columns,
        );
        res.setHeader('Content-Type', 'application/pdf');
        res.setHeader(
          'Content-Disposition',
          `attachment; filename="${filename}-${timestamp}.pdf"`,
        );
        return res.send(pdf);

      case 'json':
      default:
        return res.json(data);
    }
  }
}
