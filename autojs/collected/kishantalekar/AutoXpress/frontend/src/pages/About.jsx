import React from 'react'

function About() {
    return (
        <div>
            <div className="container-fluid g-0">
                <img src="/img/about.jpg" alt="" className="img-fluid" />
            </div>

            <div className="container p-3 my-2">
                <h1 className="text-center fw-semibold">Our Story: Fueling Your Ride, Effortlessly.</h1>
                <hr />
                <p className='fs-5'>
                    At AutoXpress, our journey began with a simple idea: making high-quality car parts, bike accessories, and essential tools easily accessible to everyone. We understood the frustration of searching through endless options, often facing either exorbitant prices or questionable quality. That's why we built AutoXpress – an online platform designed to streamline your search and deliver the parts and accessories you need, quickly and affordably.
                </p>
                <p className='fs-5'>
                    Driven by a passion for all things automotive and cycling, our team has carefully curated a comprehensive selection from trusted manufacturers. We believe that maintaining and enhancing your vehicle or bike shouldn't break the bank. By leveraging the power of the online marketplace, we've cut out unnecessary overhead, allowing us to offer competitive prices without compromising on quality.
                </p>
                <p className='fs-5'>
                    Whether you're a seasoned mechanic, a weekend DIY enthusiast, or simply looking to keep your ride in top shape, AutoXpress is your reliable partner. We're committed to providing a seamless shopping experience, backed by knowledgeable support and a dedication to getting you back on the road or trail with confidence.
                </p>
            </div>
        </div>
    )
}

export default About
