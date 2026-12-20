'use client';

interface CategoryChipsProps {
  categories: readonly string[];
  selected: string;
  onSelect: (category: string) => void;
}

export default function CategoryChips({ categories, selected, onSelect }: CategoryChipsProps) {
  const options = ['', ...categories];

  return (
    <div className="flex gap-2 overflow-x-auto pb-1" role="tablist" aria-label="店铺分类">
      {options.map((category) => {
        const active = selected === category;
        return (
          <button
            key={category || 'all'}
            type="button"
            role="tab"
            aria-selected={active}
            onClick={() => onSelect(category)}
            className={`min-h-11 shrink-0 rounded-control border px-3 text-sm font-semibold transition-colors focus-visible:outline-none focus-visible:ring-[3px] focus-visible:ring-focus
              ${active ? 'border-action bg-action text-on-action' : 'border-border-control bg-surface text-foreground hover:bg-surface-hover'}`}
          >
            {category || '全部'}
          </button>
        );
      })}
    </div>
  );
}
