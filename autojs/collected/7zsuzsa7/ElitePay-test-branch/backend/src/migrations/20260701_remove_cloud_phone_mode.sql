-- Force all existing active/inactive bindings to protocol mode
UPDATE cloud_phone_bindings SET dispatch_mode = 'protocol';
