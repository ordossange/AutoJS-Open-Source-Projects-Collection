import {
  registerDecorator,
  ValidationOptions,
  ValidationArguments,
} from 'class-validator';

export function IsSecurePin(validationOptions?: ValidationOptions) {
  return function (object: Object, propertyName: string) {
    registerDecorator({
      name: 'isSecurePin',
      target: object.constructor,
      propertyName: propertyName,
      options: validationOptions,
      validator: {
        validate(value: any, args: ValidationArguments) {
          if (typeof value !== 'string') return false;
          if (!/^\d{4,6}$/.test(value)) return false;

          // Block sequential ascending
          if (/(?:0123|1234|2345|3456|4567|5678|6789)/.test(value)) return false;

          // Block sequential descending
          if (/(?:9876|8765|7654|6543|5432|4321|3210)/.test(value)) return false;

          // Block repeated digits
          if (/^(\d)\1{3,}$/.test(value)) return false;

          // Block common weak PINs
          const weakPins = ['0000', '1111', '2222', '3333', '4444', '5555', '6666', '7777', '8888', '9999', '1212', '2121', '6969', '1004', '2580'];
          if (weakPins.includes(value)) return false;

          return true;
        },
        defaultMessage(args: ValidationArguments) {
          return 'PIN is too weak. Avoid sequential numbers (1234), repeated digits (1111), or common patterns';
        },
      },
    });
  };
}
