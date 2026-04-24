package com.bharatdarshan.data;

import com.bharatdarshan.model.HeritageSite;
import com.bharatdarshan.model.HeritageCategory;
import com.bharatdarshan.model.MustSeeElement;

import java.util.*;

public class HeritageDataStore {

        private static final List<HeritageSite> SITES = new ArrayList<>();
        private static final List<HeritageCategory> CATEGORIES = new ArrayList<>();

        static {
                buildCategories();
                buildMonuments();
                buildTemples();
                buildStupas();
                buildMuseums();
                buildStatues();
                buildTranscripts();
        }

        private static void buildCategories() {
                CATEGORIES.add(new HeritageCategory("monuments", "Monuments",
                                "Forts, palaces and imperial structures that defined India's political history",
                                "https://images.unsplash.com/photo-1564507592333-c60657eea523?w=600&q=80", "🏰", 4));
                CATEGORIES.add(new HeritageCategory("temples", "Temples",
                                "Sacred architecture representing millennia of devotion and artistry",
                                "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?w=600&q=80", "🛕", 5));
                CATEGORIES.add(new HeritageCategory("stupas", "Stupas",
                                "Buddhist hemispherical structures housing sacred relics",
                                "https://images.unsplash.com/photo-1605649487212-47bdab064df7?w=600&q=80", "☸️", 2));
                CATEGORIES.add(new HeritageCategory("museums", "Museums",
                                "Repositories of India's greatest artifacts spanning 5000 years",
                                "https://images.unsplash.com/photo-1554907984-15263bfd63bd?w=600&q=80", "🏛️", 3));
                CATEGORIES.add(new HeritageCategory("statues", "Statues",
                                "Monumental sculptures representing India's spiritual and national icons",
                                "https://images.unsplash.com/photo-1567516675977-f8c9be7ed18c?w=600&q=80", "🗿", 2));
                CATEGORIES.add(new HeritageCategory("transcripts", "Transcripts",
                                "Original inscriptions, edicts and manuscripts with scholarly explanations",
                                "https://images.unsplash.com/photo-1509023464722-18d996393ca8?w=600&q=80", "📜", 4));
        }

        private static void buildMonuments() {

                // TAJ MAHAL
                HeritageSite taj = new HeritageSite();
                taj.setId("taj-mahal");
                taj.setName("Taj Mahal");
                taj.setCategory("monuments");
                taj.setState("Uttar Pradesh");
                taj.setCity("Agra");
                taj.setImageUrl("https://images.unsplash.com/photo-1548013146-72479768bada?w=800&q=80");
                taj.setGalleryImages(Arrays.asList(
                                "https://images.unsplash.com/photo-1564507592333-c60657eea523?w=800&q=80",
                                "https://images.unsplash.com/photo-1587474260584-136574528ed5?w=800&q=80",
                                "https://images.unsplash.com/photo-1524492412937-b28074a5d7da?w=800&q=80"));
                taj.setShortDesc(
                                "The immortal symbol of love built by Mughal Emperor Shah Jahan for his beloved wife Mumtaz Mahal.");
                taj.setBuiltBy("Shah Jahan");
                taj.setBuiltYear("1632–1653 CE");
                taj.setUnescoStatus("UNESCO World Heritage Site (1983)");
                taj.setIntroduction(
                                "The Taj Mahal stands as one of the most recognised and beloved structures in human history. Built on the southern bank of the Yamuna River in Agra, this ivory-white marble mausoleum was commissioned by the Mughal Emperor Shah Jahan in memory of his beloved wife Mumtaz Mahal. Recognised universally as the jewel of Muslim art in India and one of the masterpieces of world heritage, the Taj Mahal transcends its role as a tomb and stands as a testament to eternal love, supreme craftsmanship, and the zenith of Mughal architectural achievement.");
                taj.setHistoricalBackground(
                                "Emperor Shah Jahan was devastated by the death of his third wife Arjumand Banu Begum — known as Mumtaz Mahal — in 1631 CE. To immortalise her memory, he commissioned the grandest mausoleum the world had ever seen. Construction began in 1632 CE and employed over 20,000 artisans from India, Persia, Central Asia and Europe. The white marble was transported from Makrana in Rajasthan; precious stones from Afghanistan, Tibet, Sri Lanka and Arabia. The chief architect was Ustad Ahmad Lahauri. After 21 years of construction, the main structure was completed in 1643 CE.");
                taj.setArchitecture(
                                "The Taj Mahal is a masterpiece of Mughal architecture — a perfect synthesis of Persian, Islamic, Ottoman and Indian traditions. The central dome rises 73 metres above ground, flanked by four chattris. The four minarets at corners are 40 metres tall and lean slightly outward — an earthquake precaution. The interior features the cenotaphs of Mumtaz Mahal and Shah Jahan, decorated with parchin kari inlay work using 28 types of precious stones.");
                taj.setCulturalSignificance(
                                "The Taj Mahal is not merely an architectural wonder — it is the soul of India's cultural identity. Rabindranath Tagore described it as a teardrop on the cheek of eternity. It draws over 7–8 million visitors annually. It was voted one of the New Seven Wonders of the World in 2007.");
                taj.setHighlights(Arrays.asList(
                                "Built entirely in pristine white Makrana marble from Rajasthan",
                                "Inlaid with 28 types of precious and semi-precious stones",
                                "The main dome rises to a height of 73 metres",
                                "Four minarets lean slightly outward as earthquake protection",
                                "Charbagh garden layout based on the Quranic description of Paradise",
                                "Voted one of the New Seven Wonders of the World in 2007",
                                "The colour of the Taj appears to change from pink at dawn to golden at night"));
                taj.setFacts(Arrays.asList(
                                "Over 1,000 elephants were used to transport construction materials to Agra",
                                "The reflecting pool is aligned perfectly to mirror the image of the Taj Mahal",
                                "The calligraphy on the arches is designed as an optical illusion — it appears the same size from top to bottom",
                                "Shah Jahan's original plan was to build a black marble Taj across the river as his own tomb — never completed",
                                "The entire complex covers 17 hectares including mosque, guest house and gardens"));
                taj.setTranscript("Hast az-naqsh u az rang u az bau / Har ki dar bagh-e-in jannat aayad, ba ru");
                taj.setTranscriptExplanation(
                                "This Persian couplet translates to: Beyond all colour, fragrance and form / Whoever enters the garden of this paradise, finds peace. The calligrapher Amanat Khan signed his name on the gateway — a rare privilege granted by Shah Jahan himself.");
                taj.setMustSeeElements(Arrays.asList(
                                new MustSeeElement("The Pietra Dura Inlay Work",
                                                "The flower and vine patterns inlaid with lapis lazuli, jade, crystal and coral on the marble walls are among the finest stone inlay work in the world. Each flower is composed of dozens of tiny stone pieces fitted with hairline precision.",
                                                "https://images.unsplash.com/photo-1548013146-72479768bada?w=600&q=80",
                                                "pietra dura inlay"),
                                new MustSeeElement("The Optical Illusion Calligraphy",
                                                "The Quranic inscriptions on the main gateway appear to be the same size from top to bottom. In reality they increase in size as they go higher — a deliberate optical illusion by calligrapher Amanat Khan to appear uniform to the eye.",
                                                "https://images.unsplash.com/photo-1564507592333-c60657eea523?w=600&q=80",
                                                "calligraphy optical illusion"),
                                new MustSeeElement("The Double Dome",
                                                "The Taj's dome is actually a double shell — an outer dome visible outside and a smaller inner dome visible from inside the chamber. The gap between the two creates perfect acoustics, making a single musical note echo for 28 seconds.",
                                                "https://images.unsplash.com/photo-1587474260584-136574528ed5?w=600&q=80",
                                                "double dome echo"),
                                new MustSeeElement("Dawn and Moonlit Views",
                                                "The Taj Mahal appears to change colour through the day — pinkish at dawn, dazzling white at noon, and golden under moonlight. The Archaeological Survey of India offers special moonlit viewings on full moon nights.",
                                                "https://images.unsplash.com/photo-1524492412937-b28074a5d7da?w=600&q=80",
                                                "moonlit taj mahal")));
                SITES.add(taj);

                // RED FORT
                HeritageSite redFort = new HeritageSite();
                redFort.setId("red-fort");
                redFort.setName("Red Fort");
                redFort.setCategory("monuments");
                redFort.setState("Delhi");
                redFort.setCity("Delhi");
                redFort.setImageUrl("https://images.unsplash.com/photo-1602537776009-f8ec06e58d81?w=800&q=80");
                redFort.setGalleryImages(Arrays.asList(
                                "https://images.unsplash.com/photo-1567157577867-05ccb1388e66?w=800&q=80",
                                "https://images.unsplash.com/photo-1524492412937-b28074a5d7da?w=800&q=80"));
                redFort.setShortDesc(
                                "The magnificent Mughal fortress from whose ramparts India's first Prime Minister declared independence on 15 August 1947.");
                redFort.setBuiltBy("Shah Jahan");
                redFort.setBuiltYear("1638–1648 CE");
                redFort.setUnescoStatus("UNESCO World Heritage Site (2007)");
                redFort.setIntroduction(
                                "The Red Fort (Lal Qila) is a historic fortress in Old Delhi that served as the main residence of the Mughal Emperors for nearly 200 years. Built by Shah Jahan when he shifted the Mughal capital from Agra to Delhi, the fort is India's most powerful symbol of sovereignty. On 15 August 1947 — India's first Independence Day — Prime Minister Jawaharlal Nehru unfurled the national flag here, a tradition continued by every Prime Minister to this day.");
                redFort.setHistoricalBackground(
                                "Shah Jahan built the Red Fort between 1638 and 1648 CE, naming the new city Shahjahanabad. The fort represented the zenith of Mughal creativity. After the 1857 uprising, the British converted much of the fort into a military garrison, demolishing several original Mughal structures for barracks.");
                redFort.setArchitecture(
                                "The fort's massive red sandstone walls extend 2.4 kilometres and rise to 33 metres on the river side. The main Lahori Gate and Delhi Gate are ornate entries. Inside are several palaces: Diwan-i-Aam, Diwan-i-Khas, Rang Mahal, Mumtaz Mahal, and the Royal Baths.");
                redFort.setCulturalSignificance(
                                "The Red Fort is the symbol of India's sovereignty. Every Independence Day, the Prime Minister addresses the nation from its ramparts and raises the national flag. The nightly Sound and Light Show narrates 5,000 years of Delhi's history.");
                redFort.setHighlights(Arrays.asList(
                                "Site of India's Independence Day flag-hoisting ceremony every 15 August since 1947",
                                "Massive red sandstone walls extending 2.4 km",
                                "The original Peacock Throne once stood in Diwan-i-Khas",
                                "The famous Persian couplet If there is paradise on earth inscribed in Diwan-i-Khas",
                                "Nightly Sound and Light Show narrating Delhi's 5,000-year history"));
                redFort.setFacts(Arrays.asList(
                                "The Kohinoor diamond was kept in the Diwan-i-Khas until taken by Nader Shah in 1739",
                                "The fort covers over 250 acres",
                                "During British rule, most original Mughal interior structures were demolished for barracks",
                                "The fort was originally coated with lime plaster painted white — not red"));
                redFort.setTranscript("Agar firdaus bar ru-ye zamin ast / Hamin ast o hamin ast o hamin ast");
                redFort.setTranscriptExplanation(
                                "This famous Persian couplet — If there is paradise on earth, it is here, it is here, it is here — inscribed in the Diwan-i-Khas, captures Shah Jahan's vision of creating heaven on earth within the Red Fort's walls.");
                redFort.setMustSeeElements(Arrays.asList(
                                new MustSeeElement("Diwan-i-Khas Persian Inscription",
                                                "The famous Persian couplet inscribed in gold on the marble arch of Diwan-i-Khas reads: If there is paradise on earth, it is here, it is here, it is here. This inscription was placed by Shah Jahan himself.",
                                                "https://images.unsplash.com/photo-1602537776009-f8ec06e58d81?w=600&q=80",
                                                "paradise inscription diwan"),
                                new MustSeeElement("The Lahori Gate",
                                                "The main gate of the Red Fort, the Lahori Gate faces Lahore. It is from this gate that the Prime Minister addresses the nation on Independence Day. The gate has a covered arcade and a bend added by Aurangzeb for extra defence.",
                                                "https://images.unsplash.com/photo-1567157577867-05ccb1388e66?w=600&q=80",
                                                "lahori gate independence day")));
                SITES.add(redFort);

                // QUTUB MINAR
                HeritageSite qutub = new HeritageSite();
                qutub.setId("qutub-minar");
                qutub.setName("Qutub Minar");
                qutub.setCategory("monuments");
                qutub.setState("Delhi");
                qutub.setCity("New Delhi");
                qutub.setImageUrl("https://images.unsplash.com/photo-1524492412937-b28074a5d7da?w=800&q=80");
                qutub.setGalleryImages(Arrays.asList(
                                "https://images.unsplash.com/photo-1567157577867-05ccb1388e66?w=800&q=80",
                                "https://images.unsplash.com/photo-1548013146-72479768bada?w=800&q=80"));
                qutub.setShortDesc(
                                "The world's tallest brick minaret — a 72.5-metre masterpiece built by the Delhi Sultanate in 1193 CE.");
                qutub.setBuiltBy("Qutb ud-Din Aibak / Iltutmish");
                qutub.setBuiltYear("1193–1220 CE");
                qutub.setUnescoStatus("UNESCO World Heritage Site (1993)");
                qutub.setIntroduction(
                                "The Qutub Minar is the world's tallest brick minaret, standing at 72.5 metres in the Mehrauli area of South Delhi. Built by the first rulers of the Delhi Sultanate, the Qutub Minar complex is one of the earliest and finest examples of Indo-Islamic architecture in India.");
                qutub.setHistoricalBackground(
                                "Construction of the Qutub Minar was begun by Qutb ud-Din Aibak in 1193 CE, shortly after the Muslim conquest of Delhi. Aibak completed only the first storey before his death. His successor Iltutmish added three more storeys, and Firoz Shah Tughlaq added the fifth storey in 1368 CE.");
                qutub.setArchitecture(
                                "The minaret has five distinct storeys, each with a projecting balcony. The first three storeys are made of red sandstone; the fourth and fifth are of marble and sandstone. The diameter at the base is 14.32 metres tapering to 2.75 metres at the top.");
                qutub.setCulturalSignificance(
                                "The Qutub Minar represents the birth of Islamic architecture in India. The famous non-rusting Iron Pillar nearby is one of the world's greatest metallurgical achievements of ancient India.");
                qutub.setHighlights(Arrays.asList(
                                "World's tallest brick minaret at 72.5 metres",
                                "First mosque built in India — Quwwat-ul-Islam",
                                "The Iron Pillar of Chandragupta II has not rusted in 1,600 years",
                                "Five storeys each with a projecting balcony",
                                "Intricate geometric patterns and Quranic inscriptions throughout"));
                qutub.setFacts(Arrays.asList(
                                "The Iron Pillar near the Qutub Minar is made of 98% pure iron and has resisted corrosion for 1,600 years",
                                "The minaret leans slightly — about 65 cm from vertical",
                                "The Quwwat-ul-Islam mosque used material from 27 demolished temples",
                                "Entry to the minaret is now closed after a stampede incident in 1981"));
                qutub.setMustSeeElements(Arrays.asList(
                                new MustSeeElement("The Rustless Iron Pillar",
                                                "This 7-metre tall iron pillar from the 4th century CE is one of the world's greatest metallurgical mysteries. It contains 98% pure iron and has not rusted in over 1,600 years despite being exposed to rain and atmosphere.",
                                                "https://images.unsplash.com/photo-1524492412937-b28074a5d7da?w=600&q=80",
                                                "iron pillar rust free"),
                                new MustSeeElement("Quranic Inscriptions on the Shaft",
                                                "The entire shaft of the minaret is covered with bands of intricate Quranic inscriptions in Naskh and Kufic Arabic scripts. The calligraphy increases in height as it goes up, so it remains legible from the ground.",
                                                "https://images.unsplash.com/photo-1567157577867-05ccb1388e66?w=600&q=80",
                                                "quranic calligraphy minaret")));
                SITES.add(qutub);

                // KONARK SUN TEMPLE
                HeritageSite konark = new HeritageSite();
                konark.setId("konark-sun-temple");
                konark.setName("Konark Sun Temple");
                konark.setCategory("monuments");
                konark.setState("Odisha");
                konark.setCity("Konark");
                konark.setImageUrl("https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=800&q=80");
                konark.setGalleryImages(Arrays.asList(
                                "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=800&q=80",
                                "https://images.unsplash.com/photo-1509023464722-18d996393ca8?w=800&q=80"));
                konark.setShortDesc(
                                "The 13th century Black Pagoda — a giant stone chariot of the Sun God with 24 intricately carved wheels.");
                konark.setBuiltBy("King Narasimhadeva I");
                konark.setBuiltYear("1250 CE");
                konark.setUnescoStatus("UNESCO World Heritage Site (1984)");
                konark.setIntroduction(
                                "The Konark Sun Temple on the shores of the Bay of Bengal in Odisha is one of the greatest architectural achievements of medieval India. Built in the form of a colossal chariot for the Sun God Surya, with 24 elaborately carved wheels and drawn by seven horses, the entire structure was conceived as the vehicle of the sun moving across the sky.");
                konark.setHistoricalBackground(
                                "King Narasimhadeva I of the Eastern Ganga dynasty built the Konark Sun Temple around 1250 CE after his military victory. The temple was at the peak of Odisha's Kalinga school of architecture. The temple remained buried in sand for centuries, which actually preserved its extraordinary sculptures.");
                konark.setArchitecture(
                                "The temple is designed as a giant chariot with 24 wheels (each 3 metres in diameter) carved on the base platform, pulled by seven horses representing the seven days of the week. The 24 wheels represent the 24 hours of the day.");
                konark.setCulturalSignificance(
                                "The Konark Sun Temple is one of the greatest surviving examples of Indian temple architecture. The 24 wheels are the inspiration for India's national flag wheel — the Ashoka Chakra.");
                konark.setHighlights(Arrays.asList(
                                "24 intricately carved stone wheels, each 3 metres in diameter",
                                "Entire temple designed as a giant chariot of the Sun God",
                                "The wheel design inspired the Ashoka Chakra on India's national flag",
                                "Called the Black Pagoda by European sailors — used for navigation",
                                "Features a sundial: the spokes of the wheels tell accurate time"));
                konark.setFacts(Arrays.asList(
                                "The spokes of the carved wheels function as sundials — the shadow accurately shows the time of day",
                                "Sailors called it the Black Pagoda to distinguish it from the White Pagoda at Puri",
                                "The original magnetite capstone was said to be so powerful it disrupted compasses on ships",
                                "The temple was buried under sand dunes for centuries which preserved its sculptures"));
                konark.setMustSeeElements(Arrays.asList(
                                new MustSeeElement("The Sundial Wheels",
                                                "The 24 giant stone wheels of the Konark chariot are functional sundials. Each wheel has 8 major spokes and 8 minor spokes. By using the shadow of the spokes you can tell the exact time of day with remarkable accuracy.",
                                                "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=600&q=80",
                                                "sundial wheels konark"),
                                new MustSeeElement("The Erotic Sculptures — Kama Kala",
                                                "Konark's walls are covered with explicit erotic sculptures representing Kama Kala — the art of love. Far from being obscene, scholars interpret these as part of a cosmic vision where earthly love is a stage in the spiritual journey toward divine union.",
                                                "https://images.unsplash.com/photo-1509023464722-18d996393ca8?w=600&q=80",
                                                "erotic sculptures konark kama")));
                SITES.add(konark);
        }

        private static void buildTemples() {

                // BRIHADEESWARAR
                HeritageSite brihad = new HeritageSite();
                brihad.setId("brihadeeswarar");
                brihad.setName("Brihadeeswarar Temple");
                brihad.setCategory("temples");
                brihad.setState("Tamil Nadu");
                brihad.setCity("Thanjavur");
                brihad.setImageUrl("https://images.unsplash.com/photo-1582510003544-4d00b7f74220?w=800&q=80");
                brihad.setGalleryImages(Arrays.asList(
                                "https://images.unsplash.com/photo-1621846467027-7bf8eea9fa5d?w=800&q=80",
                                "https://images.unsplash.com/photo-1582547018665-3cb5d4cb7b2c?w=800&q=80"));
                brihad.setShortDesc(
                                "The 1000-year-old Chola masterpiece — tallest temple of its era — a UNESCO World Heritage Site still in active worship.");
                brihad.setBuiltBy("Raja Raja Chola I");
                brihad.setBuiltYear("1003–1010 CE");
                brihad.setUnescoStatus("UNESCO World Heritage Site (1987) — Great Living Chola Temples");
                brihad.setIntroduction(
                                "The Brihadeeswarar Temple in Thanjavur is one of the greatest architectural achievements of ancient India. Built by Raja Raja Chola I between 1003 and 1010 CE, this temple dedicated to Lord Shiva stands as a testament to Chola technological mastery, artistic excellence, and religious devotion.");
                brihad.setHistoricalBackground(
                                "Raja Raja Chola I built this temple to celebrate his military victories and as an act of devotion to Lord Shiva. At the time, the Chola empire stretched from Sri Lanka in the south to the Ganges in the north. Thousands of devadasis, priests, musicians and servants were attached to the temple on permanent endowment.");
                brihad.setArchitecture(
                                "The vimana (tower) rises to 66 metres — one of the tallest temple towers of its era. The entire structure is built from granite. The capstone at the top weighs approximately 80 tonnes. Ancient engineers used a 6-kilometre-long inclined ramp to slide it to the top.");
                brihad.setCulturalSignificance(
                                "The Brihadeeswarar Temple is the cultural heart of Thanjavur and Tamil civilisation. It was the centre of the Bharatanatyam dance tradition. The temple's copper plate inscriptions are the most detailed records of Chola social and religious life.");
                brihad.setHighlights(Arrays.asList(
                                "Vimana tower rises 66 metres — tallest of its era",
                                "80-tonne capstone placed using a 6 km ramp — no modern machinery",
                                "UNESCO World Heritage Site since 1987",
                                "Over 1,000 years old and still an active temple with daily rituals",
                                "250+ sculptures of Shiva in different forms on the walls",
                                "The shadow of the main tower does NOT fall on the ground at noon on certain days"));
                brihad.setFacts(Arrays.asList(
                                "The shadow of the main tower does not fall on the ground at noon on certain days of the year",
                                "The Nandi in the courtyard is carved from a single rock and is 6 metres long",
                                "Raja Raja Chola I donated 24 villages and their revenues for the temple's upkeep",
                                "The frescoes on the inner walls are among the oldest surviving Chola mural paintings"));
                brihad.setTranscript("Thiruvarur Thiruvarur enru sollivida / Thirunaamam ketta theeyum ariyum");
                brihad.setTranscriptExplanation(
                                "This verse from the Thevaram (Tamil Shaiva scripture) speaks of the power of holy names. The Brihadeeswarar Temple copper plate inscriptions list donations of gold, land, devadasis, musicians and priests in extraordinary detail.");
                brihad.setMustSeeElements(Arrays.asList(
                                new MustSeeElement("The Shadowless Tower",
                                                "The most extraordinary phenomenon at Brihadeeswarar: the 66-metre vimana tower casts no shadow on the ground at noon on certain days of the year. This was reportedly engineered deliberately by Chola architects as a symbol of the sun god's presence within the temple.",
                                                "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?w=600&q=80",
                                                "shadowless tower brihadeeswarar"),
                                new MustSeeElement("The Single-Rock Nandi",
                                                "The massive Nandi bull in the temple courtyard is carved from a single piece of granite and measures 6 metres long. It is one of the largest Nandi sculptures in India, weighing over 25 tonnes, all carved from a single boulder.",
                                                "https://images.unsplash.com/photo-1621846467027-7bf8eea9fa5d?w=600&q=80",
                                                "single rock nandi bull"),
                                new MustSeeElement("The Chola Frescoes",
                                                "Hidden beneath later Nayak-era paintings are original Chola frescoes from the 11th century. Discovered only in 1930s, these paintings show Shiva and the 63 Nayanmars in extraordinary detail.",
                                                "https://images.unsplash.com/photo-1582547018665-3cb5d4cb7b2c?w=600&q=80",
                                                "chola frescoes paintings hidden")));
                SITES.add(brihad);

                // MEENAKSHI AMMAN
                HeritageSite meenakshi = new HeritageSite();
                meenakshi.setId("meenakshi-temple");
                meenakshi.setName("Meenakshi Amman Temple");
                meenakshi.setCategory("temples");
                meenakshi.setState("Tamil Nadu");
                meenakshi.setCity("Madurai");
                meenakshi.setImageUrl("https://images.unsplash.com/photo-1621846467027-7bf8eea9fa5d?w=800&q=80");
                meenakshi.setGalleryImages(Arrays.asList(
                                "https://images.unsplash.com/photo-1582547018665-3cb5d4cb7b2c?w=800&q=80",
                                "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?w=800&q=80"));
                meenakshi.setShortDesc(
                                "A 2,500-year-old temple city in Madurai with 14 soaring gopurams covered in 33,000 colourful sculptures.");
                meenakshi.setBuiltBy("Pandya Dynasty / Nayak rulers");
                meenakshi.setBuiltYear("6th century CE onwards");
                meenakshi.setUnescoStatus("Tentative UNESCO World Heritage Site");
                meenakshi.setIntroduction(
                                "The Meenakshi Amman Temple in Madurai is one of the most spectacular temple complexes in India, dedicated to Goddess Meenakshi and her consort Sundareswarar (Shiva). With 14 magnificent gopurams rising up to 52 metres and covered with thousands of colourful stucco sculptures, this temple has been the living heart of Madurai for over 2,500 years.");
                meenakshi.setHistoricalBackground(
                                "The Meenakshi Temple's origins are traced to the Sangam period (300 BCE). The temple was sacked by Malik Kafur in 1310 CE but rebuilt and expanded by the Nayak rulers in the 16th–17th centuries, who built the famous gopurams.");
                meenakshi.setArchitecture(
                                "The temple complex covers 14 acres with 14 gopurams ranging from 45 to 52 metres in height. The Hall of Thousand Pillars has 985 uniquely carved pillars. The Golden Lotus Tank at the centre is surrounded by colonnaded corridors.");
                meenakshi.setCulturalSignificance(
                                "Madurai is called the temple city for over 2,500 years. The Meenakshi Temple is the living centre of Tamil Shaiva culture. The annual Meenakshi Thirukalyanam festival draws millions.");
                meenakshi.setHighlights(Arrays.asList(
                                "14 colourful gopurams with thousands of sculptural figures",
                                "Hall of Thousand Pillars — 985 uniquely carved columns",
                                "Over 33,000 sculptures within the entire temple complex",
                                "The Golden Lotus Tank at the heart of the complex",
                                "Over 25,000 visitors daily — one of India's most visited temples"));
                meenakshi.setFacts(Arrays.asList(
                                "The temple employs over 6,000 staff",
                                "The gopuram sculptures are repainted every 12 years",
                                "Marco Polo mentioned Madurai's temple city in his 13th-century travel accounts",
                                "The fish symbol of the Pandya dynasty appears throughout the temple"));
                meenakshi.setMustSeeElements(Arrays.asList(
                                new MustSeeElement("The Musical Pillars of the Thousand Pillar Hall",
                                                "Each of the 985 pillars in the Hall of Thousand Pillars is carved to produce a different musical note when tapped. British engineers who examined these in the 1800s were baffled — they found no hollow spaces. The musical notes emerge purely from the density and composition of the granite.",
                                                "https://images.unsplash.com/photo-1621846467027-7bf8eea9fa5d?w=600&q=80",
                                                "musical pillars thousand hall madurai"),
                                new MustSeeElement("The Emerald Meenakshi Idol",
                                                "The innermost sanctum houses the idol of Meenakshi carved in green emerald — one of the rarest and most sacred idols in South India. The idol wears a different set of jewellery for each day of the week.",
                                                "https://images.unsplash.com/photo-1582547018665-3cb5d4cb7b2c?w=600&q=80",
                                                "emerald meenakshi idol sanctum")));
                SITES.add(meenakshi);

                // LOTUS TEMPLE
                HeritageSite lotus = new HeritageSite();
                lotus.setId("lotus-temple");
                lotus.setName("Lotus Temple");
                lotus.setCategory("temples");
                lotus.setState("Delhi");
                lotus.setCity("New Delhi");
                lotus.setImageUrl("https://images.unsplash.com/photo-1548013146-72479768bada?w=800&q=80");
                lotus.setGalleryImages(Arrays.asList(
                                "https://images.unsplash.com/photo-1564507592333-c60657eea523?w=800&q=80",
                                "https://images.unsplash.com/photo-1524492412937-b28074a5d7da?w=800&q=80"));
                lotus.setShortDesc(
                                "The iconic Bahai House of Worship — 27 marble petals forming a lotus — welcomes all religions without prayers or rituals.");
                lotus.setBuiltBy("Fariborz Sahba (Architect)");
                lotus.setBuiltYear("1986 CE");
                lotus.setUnescoStatus("Architectural Heritage Award");
                lotus.setIntroduction(
                                "The Lotus Temple in New Delhi is the Bahai House of Worship for the Indian subcontinent. Designed by Iranian-Canadian architect Fariborz Sahba and completed in 1986, the temple is shaped like a giant lotus flower with 27 free-standing white marble-clad petals. Unlike most temples, the Lotus Temple has no idols, no rituals and no prayers — it is open to people of all religions for silent meditation.");
                lotus.setHistoricalBackground(
                                "The Bahai Faith emphasises the spiritual unity of all humankind. The Lotus Temple was built as one of seven Bahai Houses of Worship around the world. Construction began in 1980 and was completed in 1986. Since its inauguration the temple has received over 100 million visitors.");
                lotus.setArchitecture(
                                "The temple consists of 27 free-standing marble petals arranged in three sets of nine, forming a half-open lotus blossom. The structure rises 34.27 metres at its highest point and can seat 2,500 people. The nine surrounding pools reflect the petals and create the illusion that the building floats on water.");
                lotus.setCulturalSignificance(
                                "The Lotus Temple is a symbol of India's pluralism and tolerance — a temple that belongs to all religions. It has been the most visited building in the world in several years, surpassing the Eiffel Tower in annual visitor counts.");
                lotus.setHighlights(Arrays.asList(
                                "27 marble petals arranged in three clusters of nine",
                                "Open to all religions — no rituals, no idols, no prayers",
                                "Received over 100 million visitors since 1986",
                                "Built with Pentelic marble from Greece — same as the Parthenon",
                                "Nine surrounding reflecting pools create illusion of floating on water"));
                lotus.setFacts(Arrays.asList(
                                "The Lotus Temple has been the most visited building in the world in multiple years",
                                "The lotus shape was chosen because it is sacred across Hinduism, Buddhism, Jainism and Islam",
                                "The 3D design calculations required computing power that was cutting-edge in 1976",
                                "The temple sits on 26 acres with nine ornamental ponds"));
                lotus.setMustSeeElements(Arrays.asList(
                                new MustSeeElement("The Golden Lizard",
                                                "A famous legend at the Lotus Temple tells of a golden lizard that lives on the inner marble walls. According to the story, the architect Fariborz Sahba incorporated the golden lizard as a hidden Easter egg in the geometry of the petals. Thousands of visitors crane their necks searching the interior ceiling for the golden lizard every day.",
                                                "https://images.unsplash.com/photo-1548013146-72479768bada?w=600&q=80",
                                                "golden lizard lotus temple hidden"),
                                new MustSeeElement("The Floating Illusion at Dawn",
                                                "When the nine surrounding pools are full and the morning mist rises, the Lotus Temple appears to float on water. Early morning between 7–9 AM is the best time to see this phenomenon, when the petals glow gold in the first sunlight.",
                                                "https://images.unsplash.com/photo-1564507592333-c60657eea523?w=600&q=80",
                                                "lotus temple floating water reflection dawn"),
                                new MustSeeElement("The Grand Interior Hall",
                                                "The main hall rises 34 metres under the lotus dome. The hall is designed for silence — the acoustics absorb sound rather than echo it. People from every religion sit together in this extraordinary shared silence.",
                                                "https://images.unsplash.com/photo-1524492412937-b28074a5d7da?w=600&q=80",
                                                "lotus temple interior hall silence acoustics")));
                SITES.add(lotus);

                // PURI JAGANNATH TEMPLE
                HeritageSite jagannath = new HeritageSite();
                jagannath.setId("jagannath-puri");
                jagannath.setName("Jagannath Temple, Puri");
                jagannath.setCategory("temples");
                jagannath.setState("Odisha");
                jagannath.setCity("Puri");
                jagannath.setImageUrl("https://images.unsplash.com/photo-1582510003544-4d00b7f74220?w=800&q=80");
                jagannath.setGalleryImages(Arrays.asList(
                                "https://images.unsplash.com/photo-1621846467027-7bf8eea9fa5d?w=800&q=80",
                                "https://images.unsplash.com/photo-1582547018665-3cb5d4cb7b2c?w=800&q=80"));
                jagannath.setShortDesc(
                                "One of India's four sacred dhams — the 12th century temple of Lord Jagannath where the flag always flies opposite to the wind.");
                jagannath.setBuiltBy("King Anantavarman Chodaganga Deva");
                jagannath.setBuiltYear("12th century CE");
                jagannath.setUnescoStatus("Protected Monument of National Importance");
                jagannath.setIntroduction(
                                "The Jagannath Temple at Puri, Odisha is one of the four sacred dhams of Hinduism. Dedicated to Lord Jagannath — a form of Vishnu — this magnificent 12th century temple complex hosts the world-famous Rath Yatra (chariot festival) that draws over a million pilgrims annually.");
                jagannath.setHistoricalBackground(
                                "The present temple was built in the 12th century by King Anantavarman Chodaganga Deva of the Eastern Ganga dynasty. The temple has been attacked and plundered by Muslim rulers 18 times between 1340 and 1731 CE, and each time rebuilt by Hindu kings.");
                jagannath.setArchitecture(
                                "The main Vimana (tower) rises 65 metres above the ground. The complex covers 4 acres and is surrounded by a 6-metre wall. There are four gates at the cardinal points. Inside the complex are 120 temples.");
                jagannath.setCulturalSignificance(
                                "The Jagannath Temple is the spiritual heart of Odisha. The English word juggernaut derives from Jagannath. The temple kitchen feeds up to 100,000 people daily — the world's largest community kitchen.");
                jagannath.setHighlights(Arrays.asList(
                                "One of India's four sacred Char Dhams",
                                "The Rath Yatra chariot festival draws over 1 million pilgrims",
                                "The flag at the top always flies in the opposite direction of the wind",
                                "The temple kitchen feeds up to 100,000 people daily",
                                "The English word juggernaut derives from Jagannath",
                                "The shadow of the main tower is never visible at any time of day"));
                jagannath.setFacts(Arrays.asList(
                                "The flag on top of the temple always flies in the direction opposite to the wind — defying physics",
                                "A priest climbs the 45-storey equivalent structure every single day to change the flag",
                                "The shadow of the main tower is never visible at any time of day",
                                "Birds and planes do not fly over the temple"));
                jagannath.setMustSeeElements(Arrays.asList(
                                new MustSeeElement("The Flag That Defies the Wind",
                                                "The most famous mystery of Puri Jagannath Temple: the flag at the top of the 65-metre tower always waves in the opposite direction of the sea breeze — defying the laws of physics. A priest climbs to the top every single day at sunset to manually change the flag.",
                                                "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?w=600&q=80",
                                                "flag opposite wind puri jagannath mystery"),
                                new MustSeeElement("The Shadowless Temple",
                                                "The main tower of the Jagannath Temple casts no shadow at any time of day — regardless of the sun's position. Whether this is due to the specific angle and taper of the tower or a supernatural phenomenon remains debated.",
                                                "https://images.unsplash.com/photo-1621846467027-7bf8eea9fa5d?w=600&q=80",
                                                "shadowless jagannath temple puri"),
                                new MustSeeElement("Mahaprasad — The World's Largest Temple Kitchen",
                                                "The Jagannath Temple's kitchen cooks for up to 100,000 people every day using 752 wood-fire clay pots. The most extraordinary fact: the pots are always stacked 7 on top of each other, and the food on top always cooks first — opposite to the normal rule.",
                                                "https://images.unsplash.com/photo-1582547018665-3cb5d4cb7b2c?w=600&q=80",
                                                "mahaprasad kitchen 100000 people jagannath")));
                SITES.add(jagannath);

                // KHAJURAHO
                HeritageSite khajuraho = new HeritageSite();
                khajuraho.setId("khajuraho");
                khajuraho.setName("Khajuraho Temples");
                khajuraho.setCategory("temples");
                khajuraho.setState("Madhya Pradesh");
                khajuraho.setCity("Khajuraho");
                khajuraho.setImageUrl("https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=800&q=80");
                khajuraho.setGalleryImages(Arrays.asList(
                                "https://images.unsplash.com/photo-1509023464722-18d996393ca8?w=800&q=80",
                                "https://images.unsplash.com/photo-1524492412937-b28074a5d7da?w=800&q=80"));
                khajuraho.setShortDesc(
                                "The 10th century Chandela temple complex famed for erotic sculptures that represent the complete human experience of life and liberation.");
                khajuraho.setBuiltBy("Chandela Dynasty");
                khajuraho.setBuiltYear("950–1050 CE");
                khajuraho.setUnescoStatus("UNESCO World Heritage Site (1986)");
                khajuraho.setIntroduction(
                                "The Khajuraho Group of Monuments in Madhya Pradesh is a collection of Hindu and Jain temples built by the Chandela dynasty between 950 and 1050 CE. World-famous for their Nagara-style architecture and the extraordinary erotic sculptures covering their outer walls, Khajuraho represents the zenith of medieval Indian temple art.");
                khajuraho.setHistoricalBackground(
                                "The Chandela rulers built 85 temples over a century at Khajuraho. The erotic sculptures are only about 10% of the total sculptures. After the decline of the Chandela dynasty, the temples were forgotten for centuries and became overgrown by jungle. They were rediscovered by British surveyor T.S. Burt in 1838.");
                khajuraho.setArchitecture(
                                "The temples represent the mature Nagara (North Indian) style of architecture. The Kandariya Mahadeva Temple — the largest — rises 30.5 metres. Every surface is covered with extraordinarily detailed sculptures carved so finely they appear to breathe.");
                khajuraho.setCulturalSignificance(
                                "Khajuraho's erotic sculptures represent the philosophy of Tantra — that the path to the divine passes through the full acceptance of human experience. The sculptures are placed on the outer walls (maya/illusion) while the interior sanctum is plain (representing the divine).");
                khajuraho.setHighlights(Arrays.asList(
                                "Erotic sculptures represent only 10% of total — 90% are devotional and narrative",
                                "Kandariya Mahadeva Temple rises 30.5 metres with 872 individual statues",
                                "UNESCO World Heritage Site since 1986",
                                "Built to precise astronomical alignments — east-facing for sunrise worship",
                                "Only 20 of the original 85 temples survive today"));
                khajuraho.setFacts(Arrays.asList(
                                "Khajuraho's erotic sculptures are only about 10% of the total sculptural programme",
                                "The temples were forgotten for centuries after the Chandela decline",
                                "Rediscovered by British surveyor T.S. Burt in 1838",
                                "The Kandariya Mahadeva temple has 872 statues in a space of 30 metres square"));
                khajuraho.setMustSeeElements(Arrays.asList(
                                new MustSeeElement("The Outer Wall Carvings — Kama Sutra in Stone",
                                                "The outer walls of Khajuraho temples display extraordinarily detailed erotic carvings depicting scenes from the Kama Sutra. These represent the Tantric philosophy that earthly experience is the first stage of the spiritual journey.",
                                                "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=600&q=80",
                                                "khajuraho erotic sculptures kama sutra tantric"),
                                new MustSeeElement("The Plain Inner Sanctum",
                                                "In deliberate philosophical contrast to the elaborately carved outer walls, the inner sanctum of every Khajuraho temple is completely plain — bare walls, no decoration. You enter through maya and arrive at the plain, silent divine.",
                                                "https://images.unsplash.com/photo-1509023464722-18d996393ca8?w=600&q=80",
                                                "khajuraho inner sanctum plain contrast maya divine")));
                SITES.add(khajuraho);
        }

        private static void buildStupas() {

                // SANCHI STUPA
                HeritageSite sanchi = new HeritageSite();
                sanchi.setId("sanchi-stupa");
                sanchi.setName("Sanchi Stupa");
                sanchi.setCategory("stupas");
                sanchi.setState("Madhya Pradesh");
                sanchi.setCity("Sanchi");
                sanchi.setImageUrl("https://images.unsplash.com/photo-1605649487212-47bdab064df7?w=800&q=80");
                sanchi.setGalleryImages(Arrays.asList(
                                "https://images.unsplash.com/photo-1567157577867-05ccb1388e66?w=800&q=80",
                                "https://images.unsplash.com/photo-1509023464722-18d996393ca8?w=800&q=80"));
                sanchi.setShortDesc(
                                "India's oldest stone structure — Emperor Ashoka's Buddhist monument housing relics of the Buddha's chief disciples.");
                sanchi.setBuiltBy("Emperor Ashoka");
                sanchi.setBuiltYear("3rd century BCE");
                sanchi.setUnescoStatus("UNESCO World Heritage Site (1989)");
                sanchi.setIntroduction(
                                "The Great Stupa at Sanchi is the oldest stone structure in India and one of the most important Buddhist monuments in the world. Built by Emperor Ashoka in the 3rd century BCE over relics of the Buddha, the stupa represents the moment when Ashoka — devastated by the Kalinga War — renounced violence and embraced Buddhism.");
                sanchi.setHistoricalBackground(
                                "Emperor Ashoka built the original stupa in the 3rd century BCE. During the Sunga dynasty the magnificent stone toranas (gateways) were added. The site was rediscovered by British officer H.H. Taylor in 1818 CE. The relics of two of the Buddha's chief disciples — Sariputta and Moggallana — were discovered here in 1851.");
                sanchi.setArchitecture(
                                "The Great Stupa is a hemispherical dome 36.6 metres in diameter and 16.4 metres high, surrounded by a stone railing and accessed by four elaborately carved gateways. The Buddha is never depicted in human form on the earliest carvings — only as symbols.");
                sanchi.setCulturalSignificance(
                                "Sanchi is the most important surviving monument of the Mauryan and post-Mauryan periods. The four-lion capital of the Ashoka Pillar at Sanchi became the national emblem of India. The Ashoka Chakra on the Indian national flag was inspired by the wheel symbol at Sanchi.");
                sanchi.setHighlights(Arrays.asList(
                                "Oldest stone structure in India — 3rd century BCE",
                                "Four intricately carved toranas (gateways) with Jataka tale narratives",
                                "The Buddha is depicted only symbolically — never in human form",
                                "Relics of Buddha's chief disciples Sariputta and Moggallana found here",
                                "The Ashoka Chakra on India's national flag was inspired by this site"));
                sanchi.setFacts(Arrays.asList(
                                "The carvings on the toranas were executed by ivory carvers — not stone masons",
                                "Sanchi has no connection to the life story of the Buddha",
                                "The four-lion capital Ashokan pillar here became the national emblem of India",
                                "The site was rediscovered in 1818 having been forgotten for centuries"));
                sanchi.setTranscript("Devanampiya Piyadasi laja hevam aha: Athavisati-vasabhisittena me idam anapitam");
                sanchi.setTranscriptExplanation(
                                "This excerpt from the Ashokan Minor Rock Edict at Sanchi, in Prakrit (Brahmi script), translates to: Thus speaks the Beloved of the Gods, King Piyadasi: In the twenty-eighth year of my consecration, I ordered this to be written.");
                sanchi.setMustSeeElements(Arrays.asList(
                                new MustSeeElement("The Northern Torana — Buddha's Life in Stone",
                                                "The Northern Gateway is considered the finest of the four toranas. Its three horizontal architraves depict the Seven Births of the Buddha, the Great Renunciation, and the Temptation by Mara — all without showing the Buddha as a human.",
                                                "https://images.unsplash.com/photo-1605649487212-47bdab064df7?w=600&q=80",
                                                "northern torana sanchi jataka buddha life"),
                                new MustSeeElement("The Symbolic Buddha — No Human Form",
                                                "The earliest Buddhist art principle at Sanchi was that the Buddha could not be depicted in human form. Instead, his presence is shown by: an umbrella, footprints with Dharma wheels, the Bodhi tree, an empty throne, and the Wheel of Law.",
                                                "https://images.unsplash.com/photo-1567157577867-05ccb1388e66?w=600&q=80",
                                                "aniconic buddha symbolic footprints wheel bodhi")));
                SITES.add(sanchi);

                // DHAMEK STUPA
                HeritageSite dhamek = new HeritageSite();
                dhamek.setId("dhamek-stupa");
                dhamek.setName("Dhamek Stupa, Sarnath");
                dhamek.setCategory("stupas");
                dhamek.setState("Uttar Pradesh");
                dhamek.setCity("Varanasi");
                dhamek.setImageUrl("https://images.unsplash.com/photo-1567157577867-05ccb1388e66?w=800&q=80");
                dhamek.setGalleryImages(Arrays.asList(
                                "https://images.unsplash.com/photo-1605649487212-47bdab064df7?w=800&q=80",
                                "https://images.unsplash.com/photo-1509023464722-18d996393ca8?w=800&q=80"));
                dhamek.setShortDesc(
                                "The 500 CE stupa at Sarnath marking the exact spot where the Buddha gave his first sermon — the Dhammacakkappavattana Sutta.");
                dhamek.setBuiltBy("Gupta Dynasty");
                dhamek.setBuiltYear("500 CE (original Ashokan core — 3rd century BCE)");
                dhamek.setUnescoStatus("Protected Monument of National Importance");
                dhamek.setIntroduction(
                                "The Dhamek Stupa at Sarnath, near Varanasi, marks the very spot where Gautama Buddha gave his first sermon to five disciples after attaining enlightenment at Bodh Gaya. Sarnath is one of the four most sacred Buddhist pilgrimage sites in the world.");
                dhamek.setHistoricalBackground(
                                "The original stupa at this site was built by Emperor Ashoka in the 3rd century BCE. The present Dhamek Stupa was built in 500 CE during the Gupta dynasty. Sarnath was destroyed by Turkish invader Qutb ud-Din Aibak in 1194 CE and remained buried until excavations began in the 18th century.");
                dhamek.setArchitecture(
                                "The Dhamek Stupa is a massive solid stone and brick cylinder 28 metres in diameter and 43.6 metres tall. The lower portion is made of stone slabs intricately carved with geometric and floral patterns in the Gupta style.");
                dhamek.setCulturalSignificance(
                                "Sarnath is the birthplace of Buddhism as a teaching tradition. The Sarnath Museum houses the original Ashokan Lion Capital — the national emblem of India. The First Sermon set in motion the Wheel of Dharma, the symbol that appears on India's national flag.");
                dhamek.setHighlights(Arrays.asList(
                                "Marks the exact spot of the Buddha's First Sermon",
                                "One of Buddhism's four holiest pilgrimage sites",
                                "The original Ashokan Lion Capital here became India's national emblem",
                                "Gupta-era geometric and floral carvings on the lower stone section",
                                "Sarnath Museum houses the finest collection of early Buddhist sculpture"));
                dhamek.setFacts(Arrays.asList(
                                "The Sarnath Lion Capital was adopted as India's national emblem in 1950",
                                "The Dharma Wheel depicted at Sarnath inspired the Ashoka Chakra on the national flag",
                                "The site was destroyed by Qutb ud-Din Aibak in 1194 CE",
                                "Buddhist pilgrims from Sri Lanka, China, Japan, Tibet and Thailand have built temples at Sarnath"));
                dhamek.setMustSeeElements(Arrays.asList(
                                new MustSeeElement("The Sarnath Lion Capital",
                                                "Housed in the nearby Sarnath Museum, the Ashokan Lion Capital found at Sarnath is one of the greatest masterpieces of ancient Indian sculpture. Four Asiatic lions stand back-to-back on a circular abacus. This capital became India's national emblem in 1950.",
                                                "https://images.unsplash.com/photo-1567157577867-05ccb1388e66?w=600&q=80",
                                                "sarnath lion capital ashoka national emblem"),
                                new MustSeeElement("Gupta Geometric Carvings",
                                                "The lower stone section of the Dhamek Stupa is covered with extraordinary Gupta-era geometric and floral carvings from around 500 CE. The interlocking geometric patterns represent the peak of Gupta artistic achievement.",
                                                "https://images.unsplash.com/photo-1605649487212-47bdab064df7?w=600&q=80",
                                                "dhamek stupa gupta geometric carvings floral")));
                SITES.add(dhamek);
        }

        private static void buildMuseums() {

                // NATIONAL MUSEUM
                HeritageSite natMuseum = new HeritageSite();
                natMuseum.setId("national-museum");
                natMuseum.setName("National Museum, New Delhi");
                natMuseum.setCategory("museums");
                natMuseum.setState("Delhi");
                natMuseum.setCity("New Delhi");
                natMuseum.setImageUrl("https://images.unsplash.com/photo-1554907984-15263bfd63bd?w=800&q=80");
                natMuseum.setGalleryImages(Arrays.asList(
                                "https://images.unsplash.com/photo-1518998053901-5348d3961a04?w=800&q=80",
                                "https://images.unsplash.com/photo-1554907984-15263bfd63bd?w=800&q=80"));
                natMuseum.setShortDesc(
                                "India's largest museum — 200,000 artifacts spanning 5,000 years, including the world's finest Harappan collection.");
                natMuseum.setBuiltBy("Government of India");
                natMuseum.setBuiltYear("Inaugurated 1960");
                natMuseum.setUnescoStatus("National Museum of India");
                natMuseum.setIntroduction(
                                "The National Museum of India in New Delhi is the country's largest and most important museum, housing over 200,000 artifacts spanning 5,000 years of Indian cultural history — from the Indus Valley Civilization to the Mughal period to the modern era.");
                natMuseum.setHistoricalBackground(
                                "The National Museum traces its origins to an exhibition at Rashtrapati Bhavan in 1948. The present building on Janpath was inaugurated by President Rajendra Prasad in 1960.");
                natMuseum.setArchitecture(
                                "The National Museum building is designed in the Indo-Saracenic Revival style — a synthesis of Mughal and British colonial architecture. The building features galleries arranged around a central rotunda covering 12,000 square metres of gallery space across three floors.");
                natMuseum.setCulturalSignificance(
                                "The National Museum is India's cultural repository. Its collection includes the world's finest Harappan artifacts, the Dancing Girl bronze from Mohenjo-daro, rare Mughal manuscripts, and South Indian bronzes.");
                natMuseum.setHighlights(Arrays.asList(
                                "Over 200,000 artifacts spanning 5,000 years of Indian history",
                                "World's finest collection of Harappan (Indus Valley) artifacts",
                                "The Dancing Girl bronze from Mohenjo-daro (2500 BCE)",
                                "Rare Mughal manuscripts including Baburnama and Akbarnama",
                                "Fragment of the Buddha's bone relics"));
                natMuseum.setFacts(Arrays.asList(
                                "The Dancing Girl of Mohenjo-daro (2500 BCE) is 10.8 cm tall but one of the most iconic sculptures in the world",
                                "The museum holds over 14,000 coins spanning 2,500 years",
                                "Rare items include a fragment of the Buddha's bone relics",
                                "The manuscript collection has over 13,000 documents in Sanskrit, Persian, Arabic and regional languages"));
                natMuseum.setMustSeeElements(Arrays.asList(
                                new MustSeeElement("The Dancing Girl of Mohenjo-daro",
                                                "The most famous artifact in the National Museum: a tiny bronze figurine (10.8 cm) of a girl in a dancing pose, found at Mohenjo-daro and dated to 2500 BCE. She is remarkable evidence that the Indus Valley people had advanced bronze-casting techniques 4,500 years ago.",
                                                "https://images.unsplash.com/photo-1554907984-15263bfd63bd?w=600&q=80",
                                                "dancing girl mohenjo daro bronze indus valley"),
                                new MustSeeElement("The Ashokan Lion Capital",
                                                "A replica of the famous Lion Capital of Ashoka from Sarnath stands at the museum entrance. The four back-to-back lions, the wheel of law, and the motto Satyameva Jayate make it the most politically significant artifact in Indian history.",
                                                "https://images.unsplash.com/photo-1518998053901-5348d3961a04?w=600&q=80",
                                                "ashokan lion capital sarnath national emblem")));
                SITES.add(natMuseum);

                // SALAR JUNG MUSEUM
                HeritageSite salarJung = new HeritageSite();
                salarJung.setId("salar-jung-museum");
                salarJung.setName("Salar Jung Museum");
                salarJung.setCategory("museums");
                salarJung.setState("Telangana");
                salarJung.setCity("Hyderabad");
                salarJung.setImageUrl("https://images.unsplash.com/photo-1518998053901-5348d3961a04?w=800&q=80");
                salarJung.setGalleryImages(Arrays.asList(
                                "https://images.unsplash.com/photo-1554907984-15263bfd63bd?w=800&q=80",
                                "https://images.unsplash.com/photo-1518998053901-5348d3961a04?w=800&q=80"));
                salarJung.setShortDesc(
                                "The world's largest single-person art collection — 43,000 artifacts collected over 35 years by Mir Yousuf Ali Khan Salar Jung III.");
                salarJung.setBuiltBy("Mir Yousuf Ali Khan Salar Jung III");
                salarJung.setBuiltYear("Collection 1914–1949; Museum 1951");
                salarJung.setUnescoStatus("National Museum of India");
                salarJung.setIntroduction(
                                "The Salar Jung Museum in Hyderabad houses the world's largest single-person collection of antiques — 43,000 artifacts accumulated over 35 years by Mir Yousuf Ali Khan, Salar Jung III, the Prime Minister of Hyderabad. The collection spans 5,000 years of human art from 35 countries.");
                salarJung.setHistoricalBackground(
                                "Mir Yousuf Ali Khan (1889–1949) was the Prime Minister of the Nizam of Hyderabad. He spent his entire fortune and life collecting art from around the world. He never married, dedicating his life entirely to art collection. After his death in 1949, the Indian government acquired the collection.");
                salarJung.setArchitecture(
                                "The present museum building on the south bank of the Musi River was inaugurated in 1968. It has 38 galleries spread over three floors. The most famous room is the Veiled Rebecca Gallery.");
                salarJung.setCulturalSignificance(
                                "The Salar Jung Museum is Hyderabad's greatest cultural institution and a testimony to one man's extraordinary passion for art. It uniquely collects art from all civilizations and religions without distinction.");
                salarJung.setHighlights(Arrays.asList(
                                "World's largest single-person art collection — 43,000 artifacts",
                                "Artifacts from 35 countries spanning 5,000 years",
                                "The famous Veiled Rebecca — marble veil so thin it appears real",
                                "The double-faced Mephistopheles and Margaret sculpture",
                                "Tipu Sultan's personal belongings including his famous mechanical tiger"));
                salarJung.setFacts(Arrays.asList(
                                "Salar Jung III never married — his entire life and fortune was dedicated to art collection",
                                "The Veiled Rebecca's marble veil is so thin light passes through it",
                                "Tipu Sultan's mechanical tiger is one of the most extraordinary exhibits",
                                "The museum has artifacts from ancient Egypt, China, Japan and Europe"));
                salarJung.setMustSeeElements(Arrays.asList(
                                new MustSeeElement("The Veiled Rebecca",
                                                "The most famous piece in the Salar Jung Museum: a marble sculpture of the Biblical figure Rebecca by Italian sculptor Giovanni Benzoni (1845 CE). The veil is so thin that the facial features beneath are visible through the marble, and light actually passes through it.",
                                                "https://images.unsplash.com/photo-1518998053901-5348d3961a04?w=600&q=80",
                                                "veiled rebecca marble salar jung museum hyderabad"),
                                new MustSeeElement("Tipu Sultan's Mechanical Tiger",
                                                "One of the most extraordinary artifacts: a life-size mechanical organ built for Tipu Sultan of Mysore showing a tiger mauling a British soldier. When you turn the handle, the tiger growls, the soldier raises his hand and the organ plays. Built around 1790 CE.",
                                                "https://images.unsplash.com/photo-1554907984-15263bfd63bd?w=600&q=80",
                                                "tipu sultan mechanical tiger salar jung")));
                SITES.add(salarJung);

                // INDIAN MUSEUM KOLKATA
                HeritageSite indianMuseum = new HeritageSite();
                indianMuseum.setId("indian-museum");
                indianMuseum.setName("Indian Museum, Kolkata");
                indianMuseum.setCategory("museums");
                indianMuseum.setState("West Bengal");
                indianMuseum.setCity("Kolkata");
                indianMuseum.setImageUrl("https://images.unsplash.com/photo-1554907984-15263bfd63bd?w=800&q=80");
                indianMuseum.setGalleryImages(Arrays.asList(
                                "https://images.unsplash.com/photo-1518998053901-5348d3961a04?w=800&q=80",
                                "https://images.unsplash.com/photo-1554907984-15263bfd63bd?w=800&q=80"));
                indianMuseum.setShortDesc(
                                "Asia's oldest and largest multi-purpose museum — founded 1814 — with the world's most significant collection of Buddhist relics.");
                indianMuseum.setBuiltBy("Asiatic Society of Bengal");
                indianMuseum.setBuiltYear("Founded 1814");
                indianMuseum.setUnescoStatus("National Museum of India");
                indianMuseum.setIntroduction(
                                "The Indian Museum in Kolkata is the oldest and largest multi-purpose museum in Asia, founded in 1814 by the Asiatic Society of Bengal. With over 100,000 exhibits across 60 galleries, it covers natural history, archaeology, anthropology, geology, botany and art.");
                indianMuseum.setHistoricalBackground(
                                "The Indian Museum was founded in 1814 by Dr. Nathaniel Wallich of the Asiatic Society of Bengal. It is the oldest museum in the Asia-Pacific region. The present building on Chowringhee Road was designed by Walter Granville and completed in 1878 in the Italian Renaissance style.");
                indianMuseum.setArchitecture(
                                "The museum building is a magnificent Italian Renaissance structure with an Italianate facade, large central courtyard and colonnaded galleries. The building covers an area of 6.2 acres with 60 galleries arranged around a central garden courtyard.");
                indianMuseum.setCulturalSignificance(
                                "The Indian Museum represents 200 years of continuous collection of India's natural and cultural heritage. Its Buddhist gallery is unmatched anywhere in the world. It houses the Bhutesvara Yakshi — considered one of the most beautiful sculptures of the ancient world.");
                indianMuseum.setHighlights(Arrays.asList(
                                "Oldest museum in Asia — founded 1814",
                                "Over 100,000 exhibits across 60 galleries",
                                "World's most significant collection of Buddhist relics",
                                "The Bhutesvara Yakshi — one of the most beautiful ancient sculptures",
                                "Magnificent Italian Renaissance building from 1878"));
                indianMuseum.setFacts(Arrays.asList(
                                "The Indian Museum is older than most national museums in Europe",
                                "It was founded 33 years before the British Museum was built in its current form",
                                "The museum's natural history section has specimens collected by Charles Darwin's contemporaries",
                                "The Egyptian mummy in the museum was donated by a British officer in 1880"));
                indianMuseum.setMustSeeElements(Arrays.asList(
                                new MustSeeElement("The Bhutesvara Yakshi",
                                                "The most celebrated artifact in the Indian Museum: the Bhutesvara Yakshi, a 2nd century BCE stone sculpture from Mathura showing a female yakshi of extraordinary beauty. Art historians rank it among the most beautiful sculptures of the ancient world.",
                                                "https://images.unsplash.com/photo-1554907984-15263bfd63bd?w=600&q=80",
                                                "bhutesvara yakshi sculpture mathura indian museum kolkata"),
                                new MustSeeElement("The Egyptian Mummy",
                                                "Among the Indian Museum's most unusual exhibits is an Egyptian mummy from around 600–800 BCE, donated by a British officer in 1880. The mummy is one of only a handful of Egyptian mummies in South Asia.",
                                                "https://images.unsplash.com/photo-1518998053901-5348d3961a04?w=600&q=80",
                                                "egyptian mummy indian museum kolkata oldest asia")));
                SITES.add(indianMuseum);
        }

        private static void buildStatues() {

                // STATUE OF UNITY
                HeritageSite sou = new HeritageSite();
                sou.setId("statue-of-unity");
                sou.setName("Statue of Unity");
                sou.setCategory("statues");
                sou.setState("Gujarat");
                sou.setCity("Kevadia");
                sou.setImageUrl("https://images.unsplash.com/photo-1567516675977-f8c9be7ed18c?w=800&q=80");
                sou.setGalleryImages(Arrays.asList(
                                "https://images.unsplash.com/photo-1567516675977-f8c9be7ed18c?w=800&q=80",
                                "https://images.unsplash.com/photo-1524492412937-b28074a5d7da?w=800&q=80"));
                sou.setShortDesc(
                                "The world's tallest statue at 182 metres — a tribute to Sardar Vallabhbhai Patel who unified 562 princely states into India.");
                sou.setBuiltBy("Larsen & Toubro / Sculptor Ram V. Sutar");
                sou.setBuiltYear("2013–2018 CE");
                sou.setUnescoStatus("National Heritage Monument");
                sou.setIntroduction(
                                "The Statue of Unity is the world's tallest statue at 182 metres — more than twice the height of the Statue of Liberty. Located on Sadhu Island in the Narmada River in Gujarat, it depicts Sardar Vallabhbhai Patel — India's Iron Man who unified 562 princely states into the Indian Union after independence.");
                sou.setHistoricalBackground(
                                "Sardar Vallabhbhai Patel (1875–1950) was India's first Deputy Prime Minister and Home Minister. His greatest achievement was the political integration of 562 princely states. Construction began in 2013 and was completed in 2018 at a cost of approximately Rs 2,989 crore.");
                sou.setArchitecture(
                                "The statue was designed by sculptor Ram V. Sutar and built by Larsen and Toubro. The statue is made of bronze cladding over a reinforced concrete core structure. The internal structure contains two high-speed elevators taking visitors to an observation deck at 153 metres.");
                sou.setCulturalSignificance(
                                "The Statue of Unity is India's most ambitious modern monument — a statement of national pride and tribute to the architect of Indian unity. It has transformed Kevadia into one of India's most visited tourist destinations.");
                sou.setHighlights(Arrays.asList(
                                "World's tallest statue at 182 metres — twice the Statue of Liberty",
                                "Observation deck at 153 metres with panoramic views",
                                "Uses 1,700 tonnes of bronze cladding and 18,500 tonnes of reinforced steel",
                                "Designed to withstand winds of 180 km/h and earthquakes up to 6.5 magnitude",
                                "Iron for the foundation symbolically collected from farmers across India"));
                sou.setFacts(Arrays.asList(
                                "The statue can withstand wind speeds of 180 km/h and earthquakes of 6.5 magnitude",
                                "Over 250 engineers and 3,500 workers from 40 countries worked on the construction",
                                "The observation gallery at 153 metres can accommodate 200 visitors simultaneously",
                                "Iron from over 100 million farmers across India was symbolically incorporated in the foundation"));
                sou.setMustSeeElements(Arrays.asList(
                                new MustSeeElement("The Observation Deck at 153 Metres",
                                                "The chest-level observation deck of the Statue of Unity, accessible by two high-speed elevators, sits at 153 metres. From here visitors can see the Sardar Sarovar Dam, the Narmada River valley, and on clear days the entire Vindhya mountain range.",
                                                "https://images.unsplash.com/photo-1567516675977-f8c9be7ed18c?w=600&q=80",
                                                "statue of unity observation deck 153 metres view"),
                                new MustSeeElement("The Valley of Flowers",
                                                "Around the base of the Statue of Unity, a Valley of Flowers botanical garden has been developed with over 100 species of flowering plants. At night, the statue and valley are illuminated in a spectacular light show.",
                                                "https://images.unsplash.com/photo-1524492412937-b28074a5d7da?w=600&q=80",
                                                "valley flowers statue unity light show night")));
                SITES.add(sou);

                // GOMMATESHWARA
                HeritageSite gomma = new HeritageSite();
                gomma.setId("gommateshwara");
                gomma.setName("Gommateshwara Statue");
                gomma.setCategory("statues");
                gomma.setState("Karnataka");
                gomma.setCity("Shravanabelagola");
                gomma.setImageUrl("https://images.unsplash.com/photo-1582510003544-4d00b7f74220?w=800&q=80");
                gomma.setGalleryImages(Arrays.asList(
                                "https://images.unsplash.com/photo-1621846467027-7bf8eea9fa5d?w=800&q=80",
                                "https://images.unsplash.com/photo-1582547018665-3cb5d4cb7b2c?w=800&q=80"));
                gomma.setShortDesc(
                                "The world's largest monolithic free-standing statue — 18 metres of a single granite block — a Jain icon at Shravanabelagola since 981 CE.");
                gomma.setBuiltBy("Chamundaraya (General of the Ganga King)");
                gomma.setBuiltYear("981 CE");
                gomma.setUnescoStatus("Protected Monument of National Importance");
                gomma.setIntroduction(
                                "The Gommateshwara statue at Shravanabelagola in Karnataka is the world's largest free-standing monolithic statue, carved from a single piece of granite in 981 CE. Standing 18 metres tall atop a 15-metre hill, the statue depicts Lord Bahubali — the Jain saint who stood in meditation for one year.");
                gomma.setHistoricalBackground(
                                "The statue was carved on the orders of Chamundaraya, a minister of the Ganga King Rachamalla IV, in 981 CE. The Mahamastakabhisheka (head anointing ceremony) has been performed every 12 years since 981 CE — over 1,000 years of uninterrupted religious tradition.");
                gomma.setArchitecture(
                                "The Gommateshwara statue is carved entirely from a single granite rock — a monolith. It stands 18.8 metres tall. Vines are carved on the legs representing the year-long meditation during which the saint did not move. The statue is accessible via 614 steps.");
                gomma.setCulturalSignificance(
                                "Shravanabelagola is the most important pilgrimage site for Jains worldwide. The Mahamastakabhisheka ceremony attracts over 1 million Jain pilgrims. It is one of the world's oldest continuously observed religious ceremonies.");
                gomma.setHighlights(Arrays.asList(
                                "World's largest free-standing monolithic statue — carved from a single granite rock",
                                "18.8 metres tall — built in 981 CE",
                                "Mahamastakabhisheka ceremony held every 12 years since 981 CE",
                                "Vines carved on legs represent one year of motionless meditation",
                                "614 steps to reach the statue — the last 100 must be climbed barefoot"));
                gomma.setFacts(Arrays.asList(
                                "The statue has been anointed every 12 years for over 1,000 years without interruption",
                                "During Mahamastakabhisheka, over 1,000 pots of sacred substances are poured over the head",
                                "The last 100 steps must be climbed barefoot — no shoes allowed",
                                "The statue can be seen from 25 kilometres on a clear day"));
                gomma.setMustSeeElements(Arrays.asList(
                                new MustSeeElement("The Mahamastakabhisheka — Head Anointing Ceremony",
                                                "Every 12 years, a 600-foot scaffold is built around the Gommateshwara statue and thousands of pots of milk, coconut milk, turmeric, honey, flowers, gold and sandalwood are poured over the head. The next ceremony is expected around 2030.",
                                                "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?w=600&q=80",
                                                "mahamastakabhisheka head anointing gommateshwara 12 years"),
                                new MustSeeElement("The Vine-Covered Legs — Symbol of Ultimate Renunciation",
                                                "The carved vines growing up the legs represent the year that Bahubali stood in motionless meditation — so still that vines grew up his body. This image is the Jain philosophy of complete detachment expressed in granite.",
                                                "https://images.unsplash.com/photo-1621846467027-7bf8eea9fa5d?w=600&q=80",
                                                "gommateshwara vine legs renunciation bahubali jain")));
                SITES.add(gomma);
        }

        private static void buildTranscripts() {

                // ASHOKAN EDICTS
                HeritageSite ashoka = new HeritageSite();
                ashoka.setId("ashoka-edicts");
                ashoka.setName("Ashokan Rock Edicts");
                ashoka.setCategory("transcripts");
                ashoka.setState("Multiple States");
                ashoka.setCity("Pan-India");
                ashoka.setImageUrl("https://images.unsplash.com/photo-1509023464722-18d996393ca8?w=800&q=80");
                ashoka.setGalleryImages(Arrays.asList(
                                "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=800&q=80",
                                "https://images.unsplash.com/photo-1567157577867-05ccb1388e66?w=800&q=80"));
                ashoka.setShortDesc(
                                "The oldest surviving written communications of an Indian ruler — Ashoka's moral philosophy carved in stone across 272–232 BCE.");
                ashoka.setBuiltBy("Emperor Ashoka Maurya");
                ashoka.setBuiltYear("272–232 BCE");
                ashoka.setUnescoStatus("Protected Monuments of India");
                ashoka.setIntroduction(
                                "The Ashokan Rock Edicts are inscriptions carved on rocks and stone pillars across the Indian subcontinent by Emperor Ashoka Maurya between 272–232 BCE. They are the oldest surviving written communications of an Indian monarch — carved in Brahmi, Kharosthi, Aramaic and Greek scripts.");
                ashoka.setHistoricalBackground(
                                "Emperor Ashoka's transformation followed the devastating Kalinga War of 261 BCE. Overwhelmed with remorse, Ashoka embraced Buddhism and spent the rest of his reign promoting ahimsa (non-violence), dharma and welfare measures.");
                ashoka.setArchitecture(
                                "The edicts appear on natural rock surfaces and on specially erected stone pillars. The Major Rock Edicts (14 in number) are found at Kalsi, Girnar, Sopara, Shahbazgarhi, Mansehra and Dhauli.");
                ashoka.setCulturalSignificance(
                                "The Ashokan Edicts are the foundation documents of Indian historical knowledge. James Prinsep's decipherment of Brahmi script using them in 1837 unlocked the entire pre-medieval history of India.");
                ashoka.setHighlights(Arrays.asList(
                                "Oldest deciphered inscriptions of an Indian monarch — written in 4 scripts",
                                "Major Rock Edicts found from Kandahar, Afghanistan to Andhra Pradesh",
                                "Direct evidence of Ashoka's personal remorse after the Kalinga War",
                                "Key to deciphering Brahmi script — which unlocked all pre-medieval Indian history",
                                "Major Rock Edict XIII contains Ashoka's personal account of Kalinga War remorse"));
                ashoka.setFacts(Arrays.asList(
                                "James Prinsep deciphered the Brahmi script in 1837 using Ashokan bilingual coin legends",
                                "The edicts in Kandahar (Afghanistan) are in Greek and Aramaic",
                                "Ashoka refers to himself as Devanampiya Piyadasi (Beloved of the Gods)",
                                "The edicts promote a universal ethics applicable to all religions"));
                ashoka.setTranscript(
                                "Devanampiyena Piyadasina lajina solasavasa-bhisitena atano catudasa vacanani likhapitani etani");
                ashoka.setTranscriptExplanation(
                                "From Major Rock Edict I (Brahmi script, Girnar version): By King Piyadasi, Beloved of the Gods, when he had been anointed sixteen years, these fourteen edicts were caused to be written. The Prakrit language is close to Pali — the language of Buddhist scriptures.");
                ashoka.setMustSeeElements(Arrays.asList(
                                new MustSeeElement("Rock Edict XIII — The Kalinga Remorse",
                                                "Major Rock Edict XIII contains Ashoka's most personal inscription — his account of the Kalinga War and the remorse it caused him. This is the only instance in ancient world history of a conquering king publicly expressing moral regret for a military victory.",
                                                "https://images.unsplash.com/photo-1509023464722-18d996393ca8?w=600&q=80",
                                                "rock edict XIII kalinga war remorse ashoka"),
                                new MustSeeElement("Brahmi Script — The Founding Script of India",
                                                "The Ashokan inscriptions are the earliest significant examples of Brahmi script — the mother of all Indian scripts. Every Indian alphabet descends from Brahmi. When James Prinsep deciphered it in 1837, it was as if an entire civilisation that had been mute for a thousand years suddenly began to speak.",
                                                "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=600&q=80",
                                                "brahmi script ashokan edicts mother all indian alphabets")));
                SITES.add(ashoka);
        }

        public static List<HeritageSite> getAll() {
                return Collections.unmodifiableList(SITES);
        }

        public static List<HeritageSite> getByCategory(String cat) {
                List<HeritageSite> r = new ArrayList<>();
                for (HeritageSite s : SITES)
                        if (s.getCategory().equalsIgnoreCase(cat))
                                r.add(s);
                return r;
        }

        public static HeritageSite getById(String id) {
                for (HeritageSite s : SITES)
                        if (s.getId().equalsIgnoreCase(id))
                                return s;
                return null;
        }

        public static List<HeritageSite> search(String q) {
                if (q == null || q.trim().isEmpty())
                        return new ArrayList<>();
                String lq = q.toLowerCase();
                List<HeritageSite> r = new ArrayList<>();
                for (HeritageSite s : SITES) {
                        if (matches(s, lq))
                                r.add(s);
                }
                return r;
        }

        private static boolean matches(HeritageSite s, String lq) {
                if (s.getName().toLowerCase().contains(lq))
                        return true;
                if (s.getCity().toLowerCase().contains(lq))
                        return true;
                if (s.getState().toLowerCase().contains(lq))
                        return true;
                if (s.getCategory().toLowerCase().contains(lq))
                        return true;
                if (s.getShortDesc() != null && s.getShortDesc().toLowerCase().contains(lq))
                        return true;
                if (s.getIntroduction() != null && s.getIntroduction().toLowerCase().contains(lq))
                        return true;
                if (s.getHistoricalBackground() != null && s.getHistoricalBackground().toLowerCase().contains(lq))
                        return true;
                if (s.getBuiltBy() != null && s.getBuiltBy().toLowerCase().contains(lq))
                        return true;
                if (s.getHighlights() != null)
                        for (String h : s.getHighlights())
                                if (h.toLowerCase().contains(lq))
                                        return true;
                if (s.getFacts() != null)
                        for (String f : s.getFacts())
                                if (f.toLowerCase().contains(lq))
                                        return true;
                if (s.getMustSeeElements() != null)
                        for (MustSeeElement m : s.getMustSeeElements()) {
                                if (m.getName().toLowerCase().contains(lq))
                                        return true;
                                if (m.getDescription().toLowerCase().contains(lq))
                                        return true;
                                if (m.getSearchKeyword().toLowerCase().contains(lq))
                                        return true;
                        }
                return false;
        }

        public static List<HeritageSite> filterByState(String state) {
                List<HeritageSite> r = new ArrayList<>();
                for (HeritageSite s : SITES)
                        if (s.getState().equalsIgnoreCase(state))
                                r.add(s);
                return r;
        }

        public static List<String> getAllStates() {
                Set<String> states = new LinkedHashSet<>();
                for (HeritageSite s : SITES)
                        states.add(s.getState());
                return new ArrayList<>(states);
        }

        public static List<HeritageCategory> getCategories() {
                return Collections.unmodifiableList(CATEGORIES);
        }
}