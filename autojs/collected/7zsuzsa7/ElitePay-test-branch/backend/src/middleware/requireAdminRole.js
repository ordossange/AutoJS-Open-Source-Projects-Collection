'use strict';

/**
 * Applied AFTER adminAuth. Allows only accounts with role='admin'.
 * 'operator' accounts are read-only and are rejected here.
 */
module.exports = function requireAdminRole(req, res, next) {
  if (req.admin?.role !== 'admin') {
    return res.fail('This action requires admin role', 403);
  }
  next();
};
