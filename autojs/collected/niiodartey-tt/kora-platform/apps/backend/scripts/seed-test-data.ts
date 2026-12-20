// ============================================================================
// SEED TEST DATA
// ============================================================================
// Creates test users with funded wallets for manual testing
// Users: 2 buyers, 2 sellers, 1 admin
// Each buyer gets 500 GHS, each seller gets 100 GHS
// ============================================================================

import { PrismaClient, UserRole } from '@prisma/client';
import axios from 'axios';
import { Decimal } from '@prisma/client/runtime/library'; // Import Decimal for accurate balance handling

const prisma = new PrismaClient();
const API_URL = process.env.API_URL || 'http://localhost:3000';

interface TestUser {
  email: string;
  phone: string;
  firstName: string;
  lastName: string;
  role: UserRole;
  fundAmount?: number;
}

// 🎯 FIX: Define the expected shape of the user object returned by the API
interface CreatedUser {
  id: string;
  walletId: string;
}

// 🚨 CRITICAL FIX: Update the response interface to include the accessToken
interface SignupResponse {
  user: CreatedUser;
  accessToken: string; // The token is needed for subsequent authorized calls (PIN, Deposit)
}

// 🎯 FIX: Define the expected shape of the successful response data object (no longer needed, removing to simplify)

const TEST_USERS: TestUser[] = [
  {
    email: 'buyer1@test.com',
    phone: '0241000001',
    firstName: 'Test',
    lastName: 'Buyer1',
    role: 'BUYER',
    fundAmount: 500,
  },
  {
    email: 'buyer2@test.com',
    phone: '0241000002',
    firstName: 'Test',
    lastName: 'Buyer2',
    role: 'BUYER',
    fundAmount: 500,
  },
  {
    email: 'seller1@test.com',
    phone: '0241000003',
    firstName: 'Test',
    lastName: 'Seller1',
    role: 'SELLER',
    fundAmount: 100,
  },
  {
    email: 'seller2@test.com',
    phone: '0241000004',
    firstName: 'Test',
    lastName: 'Seller2',
    role: 'SELLER',
    fundAmount: 100,
  },
  {
    email: 'admin@test.com',
    phone: '0241000005',
    firstName: 'Test',
    lastName: 'Admin',
    role: 'ADMIN',
  },
];

async function runSeed() {
  const createdUsers: any[] = [];
  console.log('════════════════════════════════════════════════════════════════');
  console.log('  SEED TEST DATA');
  console.log('════════════════════════════════════════════════════════════════');
  console.log('');

  try {
    for (const user of TEST_USERS) {
      console.log(`→ Creating user: ${user.email}...`);
      
      // Destructure role and fundAmount separately
      const { fundAmount, role, ...userData } = user;
      // PIN confirmed to pass validation
      const userPin = role !== 'ADMIN' ? '581934' : null; // Use null for no pin

      try {
        // 1. Create User via API
        const signupResponse = await axios.post(`${API_URL}/auth/signup`, {
          ...userData,
          password: 'TestPass123!',
          deviceFingerprint: `test-seed-${userData.email}`,
        });

        // Capture token and user ID
        const signupData = (signupResponse.data as SignupResponse);
        const userId = signupData.user.id;
        const accessToken = signupData.accessToken;
        
        console.log(`  ✓ User created: ${userId}`);

        // 1.5. Set User Role (If necessary, must use Prisma update)
        if (role !== 'BUYER') {
          await prisma.user.update({
            where: { id: userId },
            data: { role: role },
          });
          console.log(`  ✓ Role updated to: ${role}`);
        } else {
          console.log(`  ✓ Role defaults to: ${role}`);
        }

        // 2. Set PIN
        if (role !== 'ADMIN') {
          // Payload confirmed by SetPinDto: requires 'pin' and 'confirmPin' as strings (4-6 digits).
          await axios.post(
            `${API_URL}/auth/pin/set`, 
            { pin: userPin, confirmPin: userPin },
            { headers: { Authorization: `Bearer ${accessToken}` } }
          );
          console.log(`  ✓ PIN set: ${userPin}`);
        } else {
            console.log(`  ✓ No PIN set for ADMIN role.`);
        }

        // 3. Fund Wallet (API-driven Deposit + Webhook simulation)
        if (fundAmount && fundAmount > 0) {
          console.log(`  → Funding wallet (${fundAmount} GHS)...`);
          
          // 3a. Initiate Deposit
          const depositResponse = await axios.post(
            `${API_URL}/payments/deposit`,
            {
              amount: fundAmount,
              currency: 'GHS',
              method: 'MOMO_MTN',
              phoneNumber: userData.phone,
            },
            { headers: { Authorization: `Bearer ${accessToken}` } }
          );
          
          const paymentId = (depositResponse.data as any).paymentId;
          
          // 3b. Simulate Webhook Success
          await new Promise((resolve) => setTimeout(resolve, 1000)); // Wait for 1s
          await axios.post(`${API_URL}/webhooks/momo/mtn`, {
            externalId: paymentId,
            event: 'payment',
            status: 'SUCCESSFUL',
            amount: fundAmount,
            currency: 'GHS',
          });
          await new Promise((resolve) => setTimeout(resolve, 2000)); // Wait for 2s to ensure processing
          
          
          // ⚠️ REMOVED: CRITICAL FIX WORKAROUND
          // The manual availableBalance update is now removed since the main 
          // application logic in completeDeposit is fixed.
          
          console.log(`  ✓ Wallet funded: ${fundAmount} GHS (Available Balance now correct via API fix)`);
        }
        
        // Push user details for final summary
        createdUsers.push({
          ...user,
          balance: fundAmount || 0,
          pin: userPin,
        });
        
        console.log('');
      } catch (error: any) {
        // Use simplified error logging based on user's snippet
        const errorMsg = error.response?.data?.message || error.message;
        const errorDetails = error.response?.data?.error || '';
        console.error(`  ✗ Failed: ${errorMsg}`);
        if (errorDetails) {
          // If the message is an array (from NestJS class-validator), log it cleanly
          if (Array.isArray(errorDetails)) {
            errorDetails.forEach(detail => console.error(`    Detail: ${detail}`));
          } else {
            console.error(`    Details: ${JSON.stringify(errorDetails)}`);
          }
        }
        console.log('');
      }
    }

    // ========================================================================
    // Summary
    // ========================================================================
    console.log('════════════════════════════════════════════════════════════════');
    console.log('  SEED COMPLETE');
    console.log('════════════════════════════════════════════════════════════════');
    console.log('');
    console.log(`Created ${createdUsers.length} test users:`);
    console.log('');
    console.log('Email                    Password         PIN    Role      Balance');
    console.log('─────────────────────────────────────────────────────────────────');
    for (const user of createdUsers) {
      console.log(
        `${user.email.padEnd(24)} TestPass123!     ${(user.pin || '-').padEnd(6)} ${user.role.padEnd(9)} ${user.balance} GHS`
      );
    }
    console.log('');
    console.log('Use these credentials to login via:');
    console.log(`  POST ${API_URL}/auth/login`);
    console.log('');
    console.log('════════════════════════════════════════════════════════════════');

  } catch (error) {
    console.error('Error seeding data:', error);
    process.exit(1);
  } finally {
    await prisma.$disconnect();
  }
}

// Check if runSeed is defined before calling it
if (typeof runSeed === 'function') {
    runSeed();
}