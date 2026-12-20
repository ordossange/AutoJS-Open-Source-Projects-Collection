import React from "react";
import "./Header.css";
import Sections from "../Sections/Sections";

const Header = () => {
  return (
    <div className="holder">
      <header className="header">
        <div className="header-content flex flex-c text-center text-white">
          <h2 className="header-title text-capitalize">
            <br></br>
          </h2>
          <br />
          <h2 className="header-title text-capitalize">
            Bem vindo a AutoX - O seu portal de anúncios de automóveis.
          </h2>
          <br />
        </div>
        <Sections />
      </header>
    </div>
  );
};

export default Header;
