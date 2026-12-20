import axios from "axios";
import { useEffect, useState } from "react";
import { Link, useNavigate, useLocation } from "react-router-dom";

function Products() {
  const [products, setProducts] = useState([]);
  const location = useLocation();
  const searchParams = new URLSearchParams(location.search);

  //get all the products from database
  const getProducts = () => {
    const search = searchParams.get("search");
    const url = search
      ? `http://localhost:3001/products?search=${search}`
      : "http://localhost:3001/products";

    axios
      .get(url)
      .then((response) => {
        setProducts(response.data.products);
      })
      .catch((err) => {
        console.log(err);
      });
  };
  const navigator = useNavigate();

  //handle add to cart operation
  function handleAddCart(e) {
    //check if the user is logged in or not
    if (!localStorage.getItem("userToken")) {
      //redirect to login page since the user has not logged in
      navigator("/login");
    } else {
      //get user token since logged in and add the cart item to database
      const token = localStorage.getItem("userToken");
      axios
        .post(
          "http://localhost:3001/cart/add",
          {
            p_id: e.target.dataset.id,
            qty: 1,
          },
          {
            headers: {
              Authorization: token,
            },
          }
        )
        .then((response) => {
          window.alert("Item added to cart");
        })
        .catch((error) => {
          alert(error.response.data.message);
        });
    }
  }

  //get all the products from database on render
  useEffect(() => {
    getProducts();
  }, [location.search]); // Re-run when search parameter changes

  useEffect(() => {
    getProducts();
  }, []);
  return (
    <>
      <div className="container-fluid bg-light p-4 shadow mt-4">
        <h3 className="text-center">New Arrivals</h3>
        <hr />
        <div className="row flex-jcenter">
          {!products ? (
            <h1 className="fw-normal">Ooops! Something went Wrong.</h1>
          ) : (
            products.map((product) => (
              <div className="col-md-3 flex-center" key={product._id}>
                <div className="card">
                  <img
                    src={`http://localhost:3001${product.img[0]}`}
                    className="card-img-top"
                    alt="..."
                  />
                  <div className="card-body">
                    <h5 className="card-title">{product.p_name}</h5>
                    <p className="card-text">{product.desc}</p>
                    <div className="d-flex gap-3">
                      <Link
                        to={`/products/${product._id}`}
                        className="btn btn-primary"
                      >
                        Details
                      </Link>
                      <button
                        className="btn btn-warning"
                        data-id={product._id}
                        onClick={handleAddCart}
                      >
                        Add to Cart
                      </button>
                    </div>
                  </div>
                </div>
              </div>
            ))
          )}
        </div>
      </div>

      {/* <div className="container-fluid bg-light p-4 shadow mt-4">
        <h3 className="text-center">Popular Products</h3>
        <hr />
        <div className="row flex-jcenter">
          {!products ? (
            <h1 className="fw-normal">Ooops! Something went Wrong.</h1>
          ) : (
            products.slice(4, 8).map((product) => (
              <div className="col-md-3 flex-center" key={product._id}>
                <div className="card">
                  <img
                    src={`http://localhost:3001${product.img[0]}`}
                    className="card-img-top"
                    alt="..."
                  />
                  <div className="card-body">
                    <h5 className="card-title">{product.p_name}</h5>
                    <p className="card-text">{product.desc}</p>
                    <div className="d-flex gap-3">
                      <Link
                        to={`/products/${product._id}`}
                        className="btn btn-primary"
                      >
                        Details
                      </Link>
                      <button
                        className="btn btn-warning"
                        data-id={product._id}
                        onClick={handleAddCart}
                      >
                        Add to Cart
                      </button>
                    </div>
                  </div>
                </div>
              </div>
            ))
          )}
        </div>
      </div> */}

      {/* <div className="container-fluid bg-light p-4 shadow mt-4">
        <h3 className="text-center">Our Choice</h3>
        <hr />
        <div className="row flex-jcenter">
          {!products ? (
            <h1 className="fw-normal">Ooops! Something went Wrong.</h1>
          ) : (
            products.slice(8, 12).map((product) => (
              <div className="col-md-3 flex-center" key={product._id}>
                <div className="card">
                  <img
                    src={`http://localhost:3001${product.img[0]}`}
                    className="card-img-top"
                    alt="..."
                  />
                  <div className="card-body">
                    <h5 className="card-title">{product.p_name}</h5>
                    <p className="card-text">{product.desc}</p>
                    <div className="d-flex gap-3">
                      <Link
                        to={`/products/${product._id}`}
                        className="btn btn-primary"
                      >
                        Details
                      </Link>
                      <button
                        className="btn btn-warning"
                        data-id={product._id}
                        onClick={handleAddCart}
                      >
                        Add to Cart
                      </button>
                    </div>
                  </div>
                </div>
              </div>
            ))
          )}
        </div>
      </div> */}
    </>
  );
}

export default Products;
