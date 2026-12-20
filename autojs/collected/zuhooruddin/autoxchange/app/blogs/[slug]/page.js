'use client';
import { useState, useEffect } from 'react';
import { useParams, useRouter } from 'next/navigation';
import Link from 'next/link';
import { ArrowLeft, Clock, Eye, Calendar, Tag, Share2, ChevronRight } from 'lucide-react';
import { getBlog, getBlogs } from '@/lib/api';
import toast from 'react-hot-toast';

export default function BlogDetailPage() {
  const { slug } = useParams();
  const router = useRouter();
  const [blog, setBlog] = useState(null);
  const [related, setRelated] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    setLoading(true);
    getBlog(slug)
      .then(r => {
        setBlog(r.data.blog);
        return getBlogs({ category: r.data.blog.category, limit: 3 });
      })
      .then(r => setRelated(r.data.blogs?.filter(b => b.slug !== slug).slice(0, 2) || []))
      .catch(() => toast.error('Article not found'))
      .finally(() => setLoading(false));
  }, [slug]);

  if (loading) return (
    <div className="min-h-screen bg-[#05080f] pt-24 flex items-center justify-center">
      <div className="w-10 h-10 border-2 border-blue-500 border-t-transparent rounded-full animate-spin" />
    </div>
  );

  if (!blog) return (
    <div className="min-h-screen bg-[#05080f] pt-24 flex items-center justify-center">
      <div className="text-center">
        <h2 className="text-white text-2xl font-display font-bold mb-4">Article Not Found</h2>
        <Link href="/blogs" className="btn-primary">Back to Blog</Link>
      </div>
    </div>
  );

  return (
    <div className="min-h-screen bg-[#05080f] pt-20">
      {/* Hero Image */}
      <div className="relative h-64 md:h-96 overflow-hidden">
        <img src={blog.coverImage || `https://source.unsplash.com/1400x600/?car&sig=${blog._id}`}
          alt={blog.title} className="w-full h-full object-cover" />
        <div className="absolute inset-0 bg-gradient-to-t from-slate-950 via-slate-950/60 to-transparent" />
        <div className="absolute bottom-6 left-0 right-0 max-w-4xl mx-auto px-4 sm:px-6 lg:px-8">
          <button onClick={() => router.back()} className="flex items-center gap-2 text-slate-400 hover:text-white mb-4 text-sm transition-colors">
            <ArrowLeft className="w-4 h-4" /> Back to Blog
          </button>
          <span className="badge bg-blue-600 text-white mb-3 inline-flex"><Tag className="w-3 h-3" />{blog.category}</span>
          <h1 className="text-2xl md:text-4xl font-display font-bold text-white leading-tight">{blog.title}</h1>
        </div>
      </div>

      <div className="max-w-4xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
        {/* Meta bar */}
        <div className="flex items-center flex-wrap gap-4 text-sm text-slate-500 pb-6 border-b border-[#1a2540] mb-8">
          {blog.author && (
            <div className="flex items-center gap-2">
              <div className="w-8 h-8 rounded-full bg-blue-600 flex items-center justify-center text-sm font-bold text-white">
                {blog.author.name?.[0]?.toUpperCase()}
              </div>
              <span className="text-slate-300 font-medium">{blog.author.name}</span>
            </div>
          )}
          <span className="flex items-center gap-1.5"><Calendar className="w-4 h-4" />{blog.publishedAt ? new Date(blog.publishedAt).toLocaleDateString('en-PK', { day:'numeric', month:'long', year:'numeric' }) : 'Recently'}</span>
          <span className="flex items-center gap-1.5"><Clock className="w-4 h-4" />{blog.readTime} min read</span>
          <span className="flex items-center gap-1.5"><Eye className="w-4 h-4" />{blog.views?.toLocaleString()} views</span>
          <button onClick={() => { navigator.clipboard.writeText(window.location.href); toast.success('Link copied!'); }}
            className="ml-auto flex items-center gap-1.5 text-blue-500 hover:text-blue-400 transition-colors">
            <Share2 className="w-4 h-4" /> Share
          </button>
        </div>

        {/* Content */}
        <div className="grid grid-cols-1 lg:grid-cols-3 gap-10">
          <div className="lg:col-span-2">
            {blog.excerpt && <p className="text-slate-300 text-lg leading-relaxed mb-8 font-medium border-l-4 border-blue-600 pl-5 italic">{blog.excerpt}</p>}
            <div
              className="prose prose-invert prose-orange max-w-none text-slate-300 leading-relaxed
                prose-headings:font-display prose-headings:text-white
                prose-h2:text-2xl prose-h2:font-bold prose-h2:mt-8 prose-h2:mb-4
                prose-h3:text-xl prose-h3:font-semibold prose-h3:mt-6 prose-h3:mb-3
                prose-p:mb-4 prose-p:leading-relaxed
                prose-a:text-blue-500 prose-a:no-underline hover:prose-a:underline
                prose-strong:text-white prose-strong:font-semibold
                prose-li:text-slate-300 prose-li:mb-1"
              dangerouslySetInnerHTML={{ __html: blog.content }}
            />
            {blog.tags?.length > 0 && (
              <div className="mt-10 pt-6 border-t border-[#1a2540]">
                <p className="text-slate-500 text-sm font-medium mb-3">Tags</p>
                <div className="flex flex-wrap gap-2">
                  {blog.tags.map(tag => (
                    <span key={tag} className="badge bg-[#111827] border border-[#1a2540] text-slate-400 px-3 py-1.5">#{tag}</span>
                  ))}
                </div>
              </div>
            )}
          </div>

          {/* Sidebar */}
          <div className="space-y-6">
            {/* CTA */}
            <div className="bg-gradient-to-br from-blue-600/20 to-blue-800/10 border border-blue-600/20 rounded-2xl p-5">
              <h3 className="text-white font-display font-bold mb-2">Looking to Buy or Sell?</h3>
              <p className="text-slate-400 text-sm mb-4">Browse thousands of verified listings across Pakistan.</p>
              <Link href="/cars" className="btn-primary w-full justify-center py-2.5 text-sm">Browse Cars <ChevronRight className="w-4 h-4" /></Link>
              <Link href="/sell" className="btn-secondary w-full justify-center py-2.5 text-sm mt-2">Post Free Ad</Link>
            </div>

            {/* Related */}
            {related.length > 0 && (
              <div>
                <h3 className="text-white font-display font-semibold mb-4 text-sm uppercase tracking-wider">Related Articles</h3>
                <div className="space-y-4">
                  {related.map(b => (
                    <Link key={b._id} href={`/blogs/${b.slug}`} className="group flex gap-3">
                      <div className="w-20 h-16 rounded-lg overflow-hidden flex-shrink-0">
                        <img src={b.coverImage || `https://source.unsplash.com/200x160/?car&sig=${b._id}`}
                          alt={b.title} className="w-full h-full object-cover group-hover:scale-105 transition-transform" />
                      </div>
                      <div className="min-w-0">
                        <p className="text-slate-300 group-hover:text-blue-400 transition-colors text-sm font-medium line-clamp-2 leading-snug">{b.title}</p>
                        <p className="text-slate-600 text-xs mt-1 flex items-center gap-1"><Clock className="w-3 h-3" />{b.readTime} min</p>
                      </div>
                    </Link>
                  ))}
                </div>
                <Link href="/blogs" className="inline-flex items-center gap-1 text-blue-500 text-sm mt-4 hover:text-blue-400">
                  View all articles <ChevronRight className="w-3 h-3" />
                </Link>
              </div>
            )}
          </div>
        </div>
      </div>
    </div>
  );
}
