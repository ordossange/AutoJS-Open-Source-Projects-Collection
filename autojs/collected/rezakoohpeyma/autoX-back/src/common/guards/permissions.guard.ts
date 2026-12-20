import {
	Injectable,
	CanActivate,
	ExecutionContext,
	ForbiddenException,
} from "@nestjs/common";
import { Reflector } from "@nestjs/core";
import {
	PERMISSIONS_KEY,
	RequiredPermission,
} from "../decorators/permissions.decorator";

@Injectable()
export class PermissionsGuard implements CanActivate {
	constructor(private reflector: Reflector) {}

	canActivate(context: ExecutionContext): boolean {
		const requiredPermissions = this.reflector.getAllAndOverride<
			RequiredPermission[]
		>(PERMISSIONS_KEY, [context.getHandler(), context.getClass()]);

		if (!requiredPermissions) {
			return true;
		}

		const { user } = context.switchToHttp().getRequest();

		if (!user || !user.permissions) {
			throw new ForbiddenException("Access denied");
		}

		const hasPermission = requiredPermissions.every((requiredPerm) =>
			user.permissions.some((userPerm) => {
				const [action, subject] =
					typeof userPerm === "string"
						? userPerm.split(":")
						: [userPerm.action, userPerm.subject];

				return (
					action === requiredPerm.action && subject === requiredPerm.subject
				);
			}),
		);

		if (!hasPermission) {
			throw new ForbiddenException("Access denied");
		}

		return true;
	}
}
