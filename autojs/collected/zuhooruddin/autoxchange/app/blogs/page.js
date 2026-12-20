'use client';
import { useState, useEffect } from 'react';
import Link from 'next/link';
import { Clock, Eye, Tag, Search } from 'lucide-react';
import { getBlogs } from '@/lib/api';

const CATEGORIES = ['All','Car Reviews','Bike Reviews','Buying Guide','Market Trends','Maintenance Tips','News','EV','Comparisons'];

export default function BlogsPage() {
  const [blogs, setBlogs] = useState([]);
  const [loading, setLoading] = useState(true);
  const [activeCategory, setActiveCategory] = useState('All');
  const [search, setSearch] = useState('');
  const [page, setPage] = useState(1);
  const [pages, setPages] = useState(1);

  useEffect(() => {
    setLoading(true);
    const params = { page, limit: 9 };
    if (activeCategory !== 'All') params.category = activeCategory;
    getBlogs(params)
      .then(r => { setBlogs(r.data.blogs || []); setPages(r.data.pages || 1); })
      .catch(() => setBlogs([]))
      .finally(() => setLoading(false));
  }, [activeCategory, page]);

  const filtered = search
    ? blogs.filter(b => b.title.toLowerCase().includes(search.toLowerCase()))
    : blogs;

  return (
    <div className="min-h-screen bg-[#05080f] pt-20">
      {/* Header */}
      <div className="bg-gradient-to-br from-slate-900 to-slate-950 border-b border-[#1a2540] py-14">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 text-center">
          <p className="text-blue-500 text-sm font-semibold uppercase tracking-wider mb-2">Expert Insights</p>
          <h1 className="text-4xl font-display font-bold text-white mb-4">AutoXchange Blog</h1>
          <p className="text-slate-400 max-w-xl mx-auto mb-8">Car reviews, buying guides, market trends, and maintenance tips from Pakistan's top automotive experts.</p>
          <div className="max-w-md mx-auto relative">
            <Search className="absolute left-4 top-1/2 -translate-y-1/2 w-4 h-4 text-slate-500" />
            <input value={search} onChange={e => setSearch(e.target.value)}
              placeholder="Search articles..." className="input-field pl-11" />
          </div>
        </div>
      </div>

      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-10">
        {/* Category tabs */}
        <div className="flex gap-2 flex-wrap mb-8">
          {CATEGORIES.map(cat => (
            <button key={cat} onClick={() => { setActiveCategory(cat); setPage(1); }}
              className={`px-4 py-2 rounded-full text-sm font-medium transition-all ${activeCategory === cat ? 'bg-blue-600 text-white' : 'bg-[#111827] text-slate-400 hover:bg-[#1a2540] hover:text-white border border-[#1a2540]'}`}>
              {cat}
            </button>
          ))}
        </div>

        {loading ? (
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
            {[...Array(9)].map((_, i) => (
              <div key={i} className="card animate-pulse">
                <div className="aspect-[16/9] bg-[#111827]" />
                <div className="p-5 space-y-3">
                  <div className="h-4 bg-[#111827] rounded w-1/4" />
                  <div className="h-5 bg-[#111827] rounded w-full" />
                  <div className="h-5 bg-[#111827] rounded w-3/4" />
                  <div className="h-3 bg-[#111827] rounded w-1/2" />
                </div>
              </div>
            ))}
          </div>
        ) : filtered.length === 0 ? (
          <div className="text-center py-20">
            <div className="w-16 h-16 rounded-2xl bg-[#111827] flex items-center justify-center mx-auto mb-4">
              <Search className="w-8 h-8 text-slate-600" />
            </div>
            <h3 className="text-white font-semibold mb-2">No articles found</h3>
            <p className="text-slate-500 text-sm">Try a different category or search term.</p>
          </div>
        ) : (
          <>
            {/* Featured (first big) */}
            {page === 1 && filtered[0] && (
              <Link href={`/blogs/${filtered[0].slug}`} className="group block card mb-6 md:grid md:grid-cols-2 overflow-hidden">
                <div className="aspect-[16/9] md:aspect-auto overflow-hidden">
                  <img src={filtered[0].coverImage || `https://source.unsplash.com/800x500/?car&sig=${filtered[0]._id}`}
                    alt={filtered[0].title}
                    className="w-full h-full object-cover group-hover:scale-105 transition-transform duration-500 min-h-48" />
                </div>
                <div className="p-6 md:p-8 flex flex-col justify-center">
                  <div className="flex items-center gap-2 mb-3">
                    <span className="badge bg-blue-600 text-white">{filtered[0].category}</span>
                    {filtered[0].isFeatured && <span className="badge bg-yellow-600/20 text-yellow-400">Featured</span>}
                  </div>
                  <h2 className="text-2xl font-display font-bold text-white mb-3 group-hover:text-blue-400 transition-colors leading-snug">{filtered[0].title}</h2>
                  <p className="text-slate-400 text-sm leading-relaxed mb-5 line-clamp-3">{filtered[0].excerpt}</p>
                  <div className="flex items-center gap-4 text-xs text-slate-500">
                    {filtered[0].author?.name && <span className="flex items-center gap-1.5"><div className="w-5 h-5 rounded-full bg-blue-600 flex items-center justify-center text-xs text-white font-bold">{filtered[0].author.name[0]}</div>{filtered[0].author.name}</span>}
                    <span className="flex items-center gap-1"><Clock className="w-3 h-3" />{filtered[0].readTime} min read</span>
                    <span className="flex items-center gap-1"><Eye className="w-3 h-3" />{filtered[0].views}</span>
                  </div>
                </div>
              </Link>
            )}

            {/* Grid */}
            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
              {filtered.slice(page === 1 ? 1 : 0).map(blog => (
                <Link key={blog._id} href={`/blogs/${blog.slug}`} className="card group overflow-hidden">
                  <div className="aspect-[16/9] overflow-hidden relative">
                    <img src={blog.coverImage || `https://source.unsplash.com/600x338/?car&sig=${blog._id}`}
                      alt={blog.title}
                      className="w-full h-full object-cover group-hover:scale-105 transition-transform duration-500" />
                    <span className="absolute top-3 left-3 badge bg-[#0b1120]/90 text-blue-400"><Tag className="w-3 h-3" />{blog.category}</span>
                  </div>
                  <div className="p-5">
                    <h3 className="text-white font-semibold text-base leading-snug mb-2 group-hover:text-blue-400 transition-colors line-clamp-2">{blog.title}</h3>
                    <p className="text-slate-500 text-sm line-clamp-2 mb-4">{blog.excerpt}</p>
                    <div className="flex items-center justify-between text-xs text-slate-600">
                      <div className="flex items-center gap-3">
                        <span className="flex items-center gap-1"><Clock className="w-3 h-3" />{blog.readTime} min</span>
                        <span className="flex items-center gap-1"><Eye className="w-3 h-3" />{blog.views}</span>
                      </div>
                      {blog.author?.name && (
                        <span className="flex items-center gap-1.5">
                          <div className="w-5 h-5 rounded-full bg-blue-600 flex items-center justify-center text-xs text-white font-bold">{blog.author.name[0]}</div>
                          {blog.author.name.split(' ')[0]}
                        </span>
                      )}
                    </div>
                  </div>
                </Link>
              ))}
            </div>

            {/* Pagination */}
            {pages > 1 && (
              <div className="flex items-center justify-center gap-2 mt-10">
                <button onClick={() => setPage(p => Math.max(1, p-1))} disabled={page === 1}
                  className="px-4 py-2 rounded-xl bg-[#111827] border border-[#1a2540] text-slate-300 hover:border-blue-500 disabled:opacity-40 text-sm">Previous</button>
                {[...Array(pages)].map((_, i) => (
                  <button key={i} onClick={() => setPage(i+1)}
                    className={`w-10 h-10 rounded-xl text-sm font-medium ${page === i+1 ? 'bg-blue-600 text-white' : 'bg-[#111827] border border-[#1a2540] text-slate-400'}`}>{i+1}</button>
                ))}
                <button onClick={() => setPage(p => Math.min(pages, p+1))} disabled={page === pages}
                  className="px-4 py-2 rounded-xl bg-[#111827] border border-[#1a2540] text-slate-300 hover:border-blue-500 disabled:opacity-40 text-sm">Next</button>
              </div>
            )}
          </>
        )}
      </div>
    </div>
  );
}
