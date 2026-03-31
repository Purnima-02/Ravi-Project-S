import React, { useEffect, useState } from "react";
import BaseUrl from "../Components/BaseUrl";
import { useAuth } from "../Components/Authprovider";
import { useNavigate } from "react-router-dom";
import "../Styles/GetBlogs.css";
import { useToast } from "../Components/ToastContext";

const GetBlogList = () => {
  const { token } = useAuth();
  const navigate = useNavigate();
  const { showToast } = useToast();
  const [blogs, setBlogs] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchBlogs();
  }, []);

  const fetchBlogs = async () => {
    try {
      // 1️⃣ Fetch blog list
      const blogRes = await BaseUrl.get("/getbloglist", {
        headers: token ? { Authorization: `Bearer ${token}` } : {},
      });

      const blogList = blogRes.data;

      // 2️⃣ Fetch image BLOB for each blog
      const blogsWithImages = await Promise.all(
        blogList.map(async (blog) => {
          try {
            const imageRes = await BaseUrl.get(
              `/getblogimage/${blog.id}`,
              {
                headers: token ? { Authorization: `Bearer ${token}` } : {},
                responseType: "blob",
              }
            );

            const imageObjectUrl = URL.createObjectURL(imageRes.data);

            return {
              ...blog,
              imageBlobUrl: imageObjectUrl,
            };
          } catch (error) {
            console.error("Image load failed for blog:", blog.id);
            return {
              ...blog,
              imageBlobUrl: null,
            };
          }
        })
      );

      setBlogs(blogsWithImages);
    } catch (err) {
      console.error("Failed to fetch blogs:", err);
      showToast("Failed to load blogs", "error");
    } finally {
      setLoading(false);
    }
  };

  // Optional: cleanup blob URLs (good practice)
  useEffect(() => {
    return () => {
      blogs.forEach((blog) => {
        if (blog.imageBlobUrl) {
          URL.revokeObjectURL(blog.imageBlobUrl);
        }
      });
    };
  }, [blogs]);

  if (loading) {
    return <p style={{ textAlign: "center" }}>Loading blogs...</p>;
  }

  return (

    <>
      <div className="blog-list-page">


        <div className="blog-header">
          <h2 className="blog-list-title">Insights & Articles</h2>
          <p className="blog-list-subtitle">Explore the latest trends, tutorials, and career advice from industry experts.</p>
        </div>

        <div className="blog-list-grid">
          {blogs.length === 0 ? (
            <div className="no-blogs">
              <p>No articles found at the moment.</p>
            </div>
          ) : (
            blogs.map((blog) => (
              <div className="blog-list-card" key={blog.id}>
                <div className="blog-img-wrapper">
                  {blog.imageBlobUrl ? (
                    <img
                      src={blog.imageBlobUrl}
                      alt={blog.title}
                      className="blog-list-img"
                    />
                  ) : (
                    <div className="blog-image-placeholder">
                      <span>UpgradeU</span>
                    </div>
                  )}
                </div>

                <div className="blog-list-content">
                  <span className="blog-category">Article</span>
                  <h3>{blog.title}</h3>
                  <p>
                    {blog.content.length > 120
                      ? blog.content.substring(0, 120) + "..."
                      : blog.content}
                  </p>
                  <button className="read-more-btn">Read Article →</button>
                </div>
              </div>
            ))
          )}
        </div>
      </div>
    </>
  );
};

export default GetBlogList;
