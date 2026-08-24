

This repository contains the completed software design document I created for The Gaming Room, a client of Creative Technology Solutions (CTS). The document walks through the full design process for converting their existing Android-only game, Draw It or Lose It, into a web-based, multi-platform application. It's part of my ongoing computer science portfolio, where I'm cataloging projects that show how I approach analyzing requirements, designing software, and communicating technical decisions to a client and a development team.



Who was the client, and what did they need?

The client was The Gaming Room, a company that had built a successful Android app called Draw It or Lose It — a Pictionary-style game. The problem was that the app only ran on Android, which limited who could play it and boxed the company out of a much larger market. They wanted the game redesigned so it could run as a web-based application accessible across platforms — Windows, Mac, Linux, and mobile — instead of being locked to one operating system. My job was to design the software architecture that would make that possible, including the class structure, design patterns, and the server environment it would run on.

What did I do particularly well in developing this documentation?

I think I did well translating a fairly open-ended business problem into concrete, justified technical decisions. Rather than just listing classes, I explained why each one existed — for example, why GameService made sense as a singleton (there should only ever be one instance managing active games) and why an iterator pattern fit the way players and teams needed to be tracked and cycled through during gameplay. I also made sure the platform recommendation in the final section wasn't just a preference — it was backed by a real comparison of hosting options weighed against the client's stated needs, like cost, scalability, and cross-platform support.

What about the design process did I find helpful when it came to actually writing the code?

Working through the UML diagrams and class definitions before touching any code saved me from a lot of guesswork later. Once I had mapped out the relationships between Game, Team, Player, and Entity, and had already decided where the singleton and iterator patterns belonged, writing the actual Java classes felt much more like implementation than problem-solving. I wasn't discovering the structure of the program while coding it — I already knew it, which made the code cleaner and easier to debug.

If I could revise one part of this work, what would it be?

If I went back, I'd spend more time tightening the explanation of the iterator pattern in the design document itself. I understood why it was the right choice, but looking back, my written justification could have connected more clearly to a specific gameplay scenario — like how it manages turn order between teams — instead of describing it in more general terms. Being more concrete there would make the document more useful to someone on the development team who's implementing it without having been in my head during the design process.

How did I interpret the client's needs and build them into the software design?

The Gaming Room's core need was reach: they wanted more people, on more devices, to be able to play their game. Every design decision traced back to that. Choosing a Java-based, platform-independent architecture, recommending a Linux server for hosting, and designing classes that didn't assume any particular device or OS all came from keeping that requirement front and center. Considering user needs this closely matters because a technically elegant design that ignores what the client actually asked for isn't a success — it just becomes a solution to a problem nobody had. Since I want to end up doing this kind of work in the defense technology field, where requirements often come with strict constraints and real consequences, treating stated needs as the foundation of the design rather than an afterthought is a habit I want to keep building now.

How did I approach designing the software, and what techniques would I use again?

I started from the business problem, not the code — first understanding what The Gaming Room actually needed, then working through use cases, then modeling the classes and their relationships with UML before writing anything in Java. I also evaluated the hosting environment as its own design decision rather than an afterthought, comparing platforms against the client's requirements instead of defaulting to whatever I was most familiar with. For future projects, I'd use this same sequence again: define the problem and requirements first, model the structure visually before coding, and justify infrastructure decisions with a real comparison rather than a guess. It's a slower start, but it consistently produces a design that's easier to defend and easier for someone else to pick up and build from.
