"use client";

import React, { useState, useEffect } from "react"; // Import the useEffect hook from the 'react' package
import Link from "next/link";
import { FaBars, FaTimes } from "react-icons/fa";
import Image from "next/image";

const Navbar = () => {
  const [nav, setNav] = useState(false);
  const handleResize = () => {
    if (window.innerWidth >= 768) {
      // Assuming 768px is your md breakpoint
      setNav(false);
    }
  };

  const links = [
    {
      id: 1,
      link: "/",
    },
    {
      id: 2,
      link: "anuncios",
    },
    {
      id: 3,
      link: "sobre",
    },
  ];

  return (
    <div className="flex justify-between items-center w-full  h-20 px-4 text-white bg-black fixed-top nav">
      <h1 className="text-5xl font-signature ml-2">
        <Link
          className="link-underline link-underline-black"
          href=""
          target="_blank"
        >
          <Image
            width={500}
            height={500}
            src="/logo.jpeg"
            alt="Logo"
            className="w-16 h-16"
          />
        </Link>
      </h1>

      <nav>
        <ul className="hidden md:flex">
          {links.map(({ id, link }) => (
            <li
              key={id}
              className="nav-links px-4 cursor-pointer capitalize font-medium text-gray-500 hover:scale-105 hover:text-white duration-200 link-underline"
            >
              <Link href={link}>{link === "/" ? "home" : link}</Link>
            </li>
          ))}
        </ul>
      </nav>

      <button
        onClick={() => setNav(!nav)}
        className="cursor-pointer pr-4 z-10 text-gray-500 md:hidden"
      >
        {nav ? <FaTimes size={30} /> : <FaBars size={30} />}
      </button>

      {nav && (
        <ul className="md:hidden flex flex-col justify-center items-center absolute top-0 left-0 w-full h-screen bg-gradient-to-b from-black to-gray-800 text-gray-500 ">
          {links.map(({ id, link }) => (
            <li
              key={id}
              className="px-4 cursor-pointer capitalize py-6 text-4xl"
            >
              <Link onClick={() => setNav(!nav)} href={link}>
                {link === "/" ? "home" : link}
              </Link>
            </li>
          ))}
        </ul>
      )}
    </div>
  );
};

export default Navbar;
