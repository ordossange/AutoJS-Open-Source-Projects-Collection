"use client";

import React, { useState, useEffect } from "react"; // Import the useEffect hook from the 'react' package
import Link from "next/link";

const Sections = () => {
  const brands = [
    {
      id: 1,
      name: "Ford",
      image: "/Ford.png",
      link: "/pagina1",
    },
    {
      id: 2,
      name: "Chevy",
      image: "/Chevy.png",
      link: "/pagina2",
    },
    {
      id: 3,
      name: "Fiat",
      image: "/Fiat.png",
      link: "/pagina3",
    },
    {
      id: 4,
      name: "Honda",
      image: "/Honda.png",
      link: "/pagina4",
    },
    {
      id: 5,
      name: "Toyota",
      image: "/Toyota.png",
      link: "/pagina5",
    },
  ];
  return (
    <>
      <div
        style={{ display: "flex", gap: "20px" }}
        className="max-w-full overflow-x-auto"
      >
        {brands.map((brand) => (
          <section
            key={brand.id}
            className="Marcas"
            style={{ marginTop: "20px", marginLeft: "20px" }}
          >
            <div className="container-fluid">
              <div className="section-title">
                <h2>{brand.name}</h2>
              </div>
              <div className="Marcas-content grid" style={{ display: "flex" }}>
                <div className="image-container">
                  <Link href={brand.link}>
                    <img
                      src={brand.image}
                      alt={brand.name}
                      className="w-64 h-64"
                    />
                  </Link>
                </div>
              </div>
            </div>
          </section>
        ))}
      </div>
    </>
  );
};

export default Sections;
