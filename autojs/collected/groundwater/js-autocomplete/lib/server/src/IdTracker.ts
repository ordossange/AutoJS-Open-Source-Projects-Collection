export class IdTracker {
    map: Map<string, string>;
    rev: Map<string, string>;
    private constructor(
        private count = 0,
        private limit = 1000) {
        this.map = new Map();
        this.rev = new Map();
    }
    id(name) {
        const id = this.map.get(name);
        if (id) {
            return id;
        }
        else {
            if (this.count >= this.limit) {
                throw new Error(`E_LIMIT_IDS`);
            }
            else {
                const newId = `var${String(this.count++).padStart(3, '0')}`;
                this.map.set(name, newId);
                this.rev.set(newId, name);
                return newId;
            }
        }
    }
    name(id): string {
        return this.rev.get(id) || id;
    }
    static async New() {
        return new IdTracker();
    }
}
