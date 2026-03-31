import React, { useState } from "react";
import { Play, X } from "lucide-react";
import "../Styles/SuccessStories.css";

import gopiProfile from "../assets/SuccessImages/gopi.jpeg";
import lokeshProfile from "../assets/SuccessImages/lokesh.jpg";
import maheshProfile from "../assets/SuccessImages/mahesh.jpg";
import ramuProfile from "../assets/SuccessImages/ramu.jpg";

const data = [
  {
    name: "venkata Gopi Pathi",
    profile: gopiProfile, // fallback to existing images
    role: "Sr. Cloud Engineer at Ciber Global",
    title: "Got 2 job offers with 400% salary hike",
    story: "Learning with UpgradeU provided me the technical confidence to clear the Associate Cloud Engineer Certificate, which helped me land 2 job offers with a 400% hike within just six months of the training.",
    bgClass: "ss-bg-blue",
  },
  {
    name: "Mahesh Vennapusala",
    profile: maheshProfile,
    role: "IT Associate at Locuz",
    title: "Non-tech to an IT Associate",
    story: "I needed the right skill set to get a job in a technical role. UpgradeU helped me achieve that and even arranged interviews with a reputed organization. I received a 60% salary hike.",
    bgClass: "ss-bg-mint",
  },
  {
    name: "lokesh Reddy Ogirala",
    profile: lokeshProfile,
    role: "Software Developer at US Navy",
    title: "Fresher Landed in Dream Job",
    story: "I started out as a Developer, but was struggling as I had no advanced knowledge. I was glad that UpgradeU helped me through the learning process to gain a stronger foothold.",
    bgClass: "ss-bg-lime",
  },
  {
    name: "Ramaih Bhuvanaboina",
    profile: ramuProfile,
    role: "Sr. Lead Engg at Persistent Systems",
    title: "Becoming Financially Independant",
    story: "I was struggling to stay afloat financially. Upskilling with UpgradeU added worth to my career and I became financially independent. I am now able to support my family with a stable job.",
    bgClass: "ss-bg-peach",
    videoUrl: "https://www.youtube.com/embed/dQw4w9WgXcQ"
  }
];

const LearnerSuccess = () => {
  const [activeIdx, setActiveIdx] = useState(0);
  const [activeVideoUrl, setActiveVideoUrl] = useState(null);

  return (
    <section className="ss-section">
      <div className="ss-container">
        {/* Left Stats Block */}
        <div className="ss-stats-block">
          <h2>3,00,000+</h2>
          <p>Careers Advanced</p>
        </div>

        {/* Accordion Wrapper */}
        <div className="ss-accordion-wrapper" onMouseLeave={() => setActiveIdx(0)}>
          {data.map((item, idx) => {
            const isActive = activeIdx === idx;
            return (
              <div
                key={idx}
                className={`ss-accordion-item ${item.bgClass} ${isActive ? "active" : ""}`}
                onMouseEnter={() => setActiveIdx(idx)}
              >
                {isActive ? (
                   <div className="ss-content-expanded">
                     <h3 className="ss-title-expanded">{item.title}</h3>
                     <p className="ss-story">{item.story}</p>
                     <button className="ss-hear-story-btn" onClick={() => setActiveVideoUrl(item.videoUrl || "https://www.youtube.com/embed/dQw4w9WgXcQ")}>
                       <span className="play-icon-wrapper">
                         <Play size={12} fill="white" className="play-svg" />
                       </span>
                       Hear My Story
                     </button>
                     
                     <div className="ss-profile-expanded">
                       <img src={item.profile} alt={item.name} />
                       <div className="ss-profile-info">
                         <h4>{item.name}</h4>
                         <p>{item.role}</p>
                       </div>
                     </div>
                   </div>
                ) : (
                   <div className="ss-content-collapsed">
                     <h3 className="ss-title-collapsed">{item.title}</h3>
                     <div className="ss-profile-collapsed">
                       <img src={item.profile} alt={item.name} />
                       <h4>{item.name}</h4>
                     </div>
                   </div>
                )}
              </div>
            );
          })}
        </div>
      </div>

      {/* Video Modal */}
      {activeVideoUrl && (
        <div className="ss-modal-overlay" onClick={() => setActiveVideoUrl(null)}>
          <div className="ss-modal-content" onClick={(e) => e.stopPropagation()}>
            <button className="ss-modal-close" onClick={() => setActiveVideoUrl(null)}>
              <X size={24} />
            </button>
            <div className="ss-video-container">
              <iframe 
                width="100%" 
                height="100%" 
                src={activeVideoUrl} 
                title="Success Story" 
                frameBorder="0" 
                allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture" 
                allowFullScreen
              ></iframe>
            </div>
          </div>
        </div>
      )}
    </section>
  );
};

export default LearnerSuccess;
