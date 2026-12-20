import {
  registerDecorator,
  ValidationOptions,
  ValidatorConstraint,
  ValidatorConstraintInterface,
} from 'class-validator';

@ValidatorConstraint({ async: false })
export class IsGhanaPhoneConstraint implements ValidatorConstraintInterface {
  validate(phone: string) {
    // Ghana phone format: +233XXXXXXXXX or 0XXXXXXXXX
    const ghanaPhoneRegex = /^(\+233|0)[2-5][0-9]{8}$/;
    return ghanaPhoneRegex.test(phone);
  }

  defaultMessage() {
    return 'Phone number must be a valid Ghana phone number';
  }
}

export function IsGhanaPhone(validationOptions?: ValidationOptions) {
  return function (object: object, propertyName: string) {
    registerDecorator({
      target: object.constructor,
      propertyName: propertyName,
      options: validationOptions,
      constraints: [],
      validator: IsGhanaPhoneConstraint,
    });
  };
}
