import {
	BadRequestException,
	ConflictException,
	Injectable,
	InternalServerErrorException,
	NotFoundException,
} from "@nestjs/common";
import type { PaginatedResponseDto } from "../../common/pagination/dto/paginated-response.dto";
import { paginateResponse } from "../../utils/paginate.util";
import type { NullableType } from "../../utils/types/nullable.type";
import type { User } from "./domain/user";
import type { ChangeUserStatusDto } from "./dto/change-user-status-dto";
import type { CreateUserDto } from "./dto/create-user.dto";
import { QueryUserDto } from "./dto/query-user.dto";
import type { UpdateUserDto } from "./dto/update-user.dto";
import { UserMapper } from "./infrastructure/persistence/drizzle/mappers/user.mapper";
import {
	FindManyUsersCriteria,
	UserRepository,
} from "./infrastructure/persistence/user.repository";
import { UserRow } from "./types/user";
import { hashValue } from "../../utils/hash.util";
import { SortOrder } from "../../common/enums/sort-order";
import { RoleRepository } from "../roles/infrastructure/persistence/roles.repository";
import { RegisterDto } from "../auth/dto/register.dto";

@Injectable()
export class UsersService {
	constructor(
		private readonly usersRepository: UserRepository,
		private readonly rolesRepository: RoleRepository,
	) {}

	private extractCriteria(
		query: QueryUserDto,
	): Omit<FindManyUsersCriteria, "paginationOptions"> {
		const filterOptions = {
			search: query.search,
			isActive: query.isActive,
			createdFrom: query.createdFrom,
			createdTo: query.createdTo,
			updatedFrom: query.updatedFrom,
			updatedTo: query.updatedTo,
		};
		const sortOptions = query.sortBy
			? { field: query.sortBy, order: query.sortOrder ?? SortOrder.DESC }
			: null;
		return { filterOptions, sortOptions };
	}

	async registerUser(registerDto: RegisterDto): Promise<User> {
		const defaultRole = await this.rolesRepository.findByName("user");

		if (!defaultRole) {
			throw new InternalServerErrorException(
				"System configuration error: Default role is missing",
			);
		}

		const password = await hashValue(registerDto.password);

		return this.usersRepository.create({
			...registerDto,
			password,
			isActive: true,
			roleIds: [defaultRole.id],
		});
	}

	async create(createUserDto: CreateUserDto): Promise<UserRow> {
		const { roleIds, password: plainPassword } = createUserDto;

		if (roleIds?.length) {
			const validRoles = await this.rolesRepository.findByIds(roleIds);

			if (validRoles.length !== roleIds.length) {
				throw new BadRequestException("Invalid roles provided");
			}
		}
		const password = await hashValue(plainPassword);
		const createdUser = await this.usersRepository.create({
			...createUserDto,
			password,
		});

		return UserMapper.toDomain(createdUser)!;
	}

	async findManyWithPagination(
		query: QueryUserDto,
	): Promise<PaginatedResponseDto<UserRow>> {
		const { page = 1, limit = 10 } = query;
		const safeLimit = Math.min(limit, 50);
		const { filterOptions, sortOptions } = this.extractCriteria(query);

		const users = await this.usersRepository.findManyWithPagination({
			filterOptions,
			sortOptions,
			paginationOptions: { page, limit: safeLimit },
		});

		const total = await this.usersRepository.count(filterOptions, false);
		return paginateResponse(users, total, { page, limit: safeLimit });
	}

	async getDeletedUsers(
		query: QueryUserDto,
	): Promise<PaginatedResponseDto<User>> {
		const { page = 1, limit = 10 } = query;
		const safeLimit = Math.min(limit, 50);
		const { filterOptions, sortOptions } = this.extractCriteria(query);

		const users = await this.usersRepository.getDeletedUsers({
			filterOptions,
			sortOptions,
			paginationOptions: { page, limit: safeLimit },
		});

		const total = await this.usersRepository.count(filterOptions, true);
		return paginateResponse(users, total, { page, limit: safeLimit });
	}

	async restoreUser(id: User["id"]): Promise<UserRow> {
		const user = await this.usersRepository.findById(id);
		if (!user) {
			throw new NotFoundException("User not found");
		}
		if (!user.deletedAt) {
			throw new BadRequestException("User is not currently deleted");
		}

		const restoredUser = await this.usersRepository.restore(id);
		return restoredUser;
	}

	async findById(id: User["id"]): Promise<NullableType<UserRow>> {
		const user = await this.usersRepository.findById(id);
		if (!user) {
			throw new NotFoundException("User not found");
		}
		return user;
	}

	async findByPhoneNumber(phoneNumber: string): Promise<NullableType<User>> {
		return this.usersRepository.findByPhoneNumber(phoneNumber);
	}

	async changeStatus(dto: ChangeUserStatusDto) {
		const users = await this.usersRepository.findByIds(dto.ids);
		if (users.length === 0) {
			throw new NotFoundException("Users not found");
		}
		if (users.length !== dto.ids.length) {
			throw new BadRequestException("Some user IDs are invalid");
		}

		const updatedUsers = await this.usersRepository.changeStatus(dto);
		return updatedUsers;
	}

	async update(id: User["id"], dto: UpdateUserDto): Promise<UserRow> {
		if (Object.keys(dto).length === 0) {
			throw new BadRequestException("No data provided for update");
		}

		const { roleIds, ...userData } = dto;

		if (userData.phoneNumber) {
			const existing = await this.usersRepository.findByPhoneNumber(
				userData.phoneNumber,
			);
			if (existing && existing.id !== id) {
				throw new ConflictException("Phone number already exists");
			}
		}

		if (userData.password) {
			userData.password = await hashValue(userData.password);
		}

		if (roleIds !== undefined && roleIds.length > 0) {
			const validRoles = await this.rolesRepository.findByIds(roleIds);
			if (validRoles.length !== roleIds.length) {
				throw new BadRequestException("One or more provided roles are invalid");
			}
		}

		const user = await this.usersRepository.update(id, userData, roleIds);

		if (!user) {
			throw new NotFoundException("User not found");
		}

		return user;
	}

	async remove(id: User["id"]) {
		await this.usersRepository.remove(id);
	}
}
