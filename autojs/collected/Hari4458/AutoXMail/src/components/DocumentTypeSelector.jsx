import React, { useState } from 'react';
import { DOCUMENT_CATEGORIES } from '../data/documentTemplates';
import { FileText, Search, X, Check } from 'lucide-react';

export default function DocumentTypeSelector({ selectedTemplateId, onSelectTemplate, onClose }) {
  const [activeCategory, setActiveCategory] = useState(DOCUMENT_CATEGORIES[0].category);
  const [searchQuery, setSearchQuery] = useState('');

  const currentCategoryObj = DOCUMENT_CATEGORIES.find(c => c.category === activeCategory) || DOCUMENT_CATEGORIES[0];

  // Filter items across all categories if search active, or current category
  const displayedItems = searchQuery.trim()
    ? DOCUMENT_CATEGORIES.flatMap(c => c.items.map(item => ({ ...item, category: c.category }))).filter(item =>
        item.title.toLowerCase().includes(searchQuery.toLowerCase()) ||
        item.category.toLowerCase().includes(searchQuery.toLowerCase()) ||
        item.subject.toLowerCase().includes(searchQuery.toLowerCase())
      )
    : currentCategoryObj.items;

  return (
    <div className="fixed inset-0 bg-slate-900/60 backdrop-blur-xs z-50 flex items-center justify-center p-4">
      <div className="bg-white rounded-2xl border border-slate-200 shadow-2xl max-w-4xl w-full max-h-[85vh] flex flex-col overflow-hidden animate-in fade-in zoom-in-95 duration-200">
        
        {/* Modal Header */}
        <div className="p-6 border-b border-slate-100 flex items-center justify-between bg-slate-50/50">
          <div className="flex items-center space-x-3">
            <div className="w-10 h-10 rounded-xl bg-indigo-50 border border-indigo-100 flex items-center justify-center text-indigo-600">
              <FileText className="w-5 h-5" />
            </div>
            <div>
              <h2 className="text-lg font-bold text-slate-900">Select Document / Email Type</h2>
              <p className="text-xs text-slate-500">Choose a pre-formatted template with dynamic variable tags</p>
            </div>
          </div>
          <button
            onClick={onClose}
            className="w-8 h-8 rounded-lg text-slate-400 hover:text-slate-600 hover:bg-slate-100 flex items-center justify-center transition-all"
          >
            <X className="w-5 h-5" />
          </button>
        </div>

        {/* Search Bar */}
        <div className="p-4 border-b border-slate-100 bg-white">
          <div className="relative">
            <Search className="w-4 h-4 text-slate-400 absolute left-3.5 top-3" />
            <input
              type="text"
              placeholder="Search document templates (e.g. Offer Letter, Certificate, Invoice, Payslip)..."
              value={searchQuery}
              onChange={(e) => setSearchQuery(e.target.value)}
              className="w-full bg-slate-50 border border-slate-200 rounded-xl pl-10 pr-4 py-2.5 text-xs text-slate-900 placeholder-slate-400 focus:ring-2 focus:ring-indigo-500 focus:bg-white outline-none"
            />
            {searchQuery && (
              <button
                onClick={() => setSearchQuery('')}
                className="absolute right-3 top-2.5 text-xs text-slate-400 hover:text-slate-600"
              >
                Clear
              </button>
            )}
          </div>
        </div>

        {/* Content Grid with Category Sidebar */}
        <div className="flex-1 flex overflow-hidden">
          
          {/* Category Tabs (Sidebar) */}
          {!searchQuery && (
            <div className="w-56 bg-slate-50 border-r border-slate-200 p-3 overflow-y-auto space-y-1">
              {DOCUMENT_CATEGORIES.map((cat) => (
                <button
                  key={cat.category}
                  onClick={() => setActiveCategory(cat.category)}
                  className={`w-full text-left px-3 py-2.5 rounded-xl text-xs font-semibold flex items-center justify-between transition-all ${
                    activeCategory === cat.category
                      ? 'bg-indigo-600 text-white shadow-xs'
                      : 'text-slate-700 hover:bg-slate-200/60'
                  }`}
                >
                  <span>{cat.category}</span>
                  <span className={`text-[10px] px-1.5 py-0.5 rounded-md ${
                    activeCategory === cat.category ? 'bg-indigo-700 text-indigo-100' : 'bg-slate-200 text-slate-600'
                  }`}>
                    {cat.items.length}
                  </span>
                </button>
              ))}
            </div>
          )}

          {/* Items Grid */}
          <div className="flex-1 p-6 overflow-y-auto bg-slate-50/30">
            <div className="grid grid-cols-1 sm:grid-cols-2 gap-3">
              {displayedItems.map((item) => {
                const isSelected = selectedTemplateId === item.id;
                return (
                  <div
                    key={item.id}
                    onClick={() => {
                      onSelectTemplate(item);
                      onClose();
                    }}
                    className={`p-4 rounded-xl border cursor-pointer transition-all ${
                      isSelected
                        ? 'bg-indigo-50/60 border-indigo-500 shadow-xs'
                        : 'bg-white border-slate-200 hover:border-indigo-300 hover:shadow-sm'
                    }`}
                  >
                    <div className="flex items-start justify-between">
                      <h4 className="text-xs font-bold text-slate-900">{item.title}</h4>
                      {isSelected && (
                        <div className="w-5 h-5 rounded-full bg-indigo-600 text-white flex items-center justify-center">
                          <Check className="w-3 h-3" />
                        </div>
                      )}
                    </div>
                    <p className="text-[11px] text-slate-500 line-clamp-1 mt-1 font-mono bg-slate-50 p-1.5 rounded-md border border-slate-100">
                      Subject: {item.subject}
                    </p>
                    {item.category && searchQuery && (
                      <span className="inline-block text-[10px] font-semibold text-indigo-600 bg-indigo-50 px-2 py-0.5 rounded-md mt-2">
                        {item.category}
                      </span>
                    )}
                  </div>
                );
              })}

              {displayedItems.length === 0 && (
                <div className="col-span-full py-12 text-center text-slate-400 text-xs">
                  No document templates found matching "{searchQuery}".
                </div>
              )}
            </div>
          </div>

        </div>

        {/* Footer */}
        <div className="p-4 border-t border-slate-200 bg-white flex justify-end">
          <button
            onClick={onClose}
            className="px-4 py-2 bg-slate-100 hover:bg-slate-200 text-slate-700 text-xs font-semibold rounded-xl transition-all"
          >
            Cancel
          </button>
        </div>

      </div>
    </div>
  );
}
