"use client";

import React, { useState, useEffect } from 'react';
import "./Footer.css";

const Footer = () => (
  <footer>
    <div className="background">
      <div className="container">
        {/* Começo ul 1 */}
        <ul>
          <h3 className="text-2xl">Sobre nós</h3>
          <p>A AutoX é uma plataforma de anúncios de automóveis.</p>
        </ul>
        {/* Fim ul 1 */}
        {/* Começo ul 2 */}
        <ul>
          <h3 className="text-2xl">Redes Sociais</h3>
          <li>
            <a href="https://www.facebook.com" target="_blank">
              Facebook
            </a>
          </li>
          <li>
            <a href="https://www.instagram.com" target="_blank">
              Instagram
            </a>
          </li>
          <li>
            <a href="https://www.twitter.com" target="_blank">
              Twitter
            </a>
          </li>
        </ul>
        {/* Fim ul 2 */}
        {/* Começo ul 3 */}
        <ul>
          <h3 className="text-2xl">Suporte</h3>
          <li>
            <a href="/faq">FAQ</a>
          </li>
          <li>
            <a href="/funcionamento">Como Funciona</a>
          </li>
        </ul>
        {/* Começo ul 4 */}
        <ul>
          <h3 className="text-2xl">Contato</h3>
          <p>
            <b>Telefone / Whatsapp</b>
          </p>
          <p>(84)99999-9999</p>
          <p className="mt-3">
            <b>Email</b>
          </p>
          <p>email@autox.com.br</p>
        </ul>
        {/* Fim ul 4 */}
      </div>
    </div>
    <div className="rights">
      <p>© 2024 AutoX. Todos os direitos reservados.</p>
    </div>
  </footer>
);

export default Footer;