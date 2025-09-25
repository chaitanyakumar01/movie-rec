document.addEventListener('DOMContentLoaded', () => {
    const getMoviesBtn = document.getElementById('get-movies-btn');
    const industrySelect = document.getElementById('industry-select');
    const genreSelect = document.getElementById('genre-select');
    const movieListDiv = document.getElementById('movie-list');

    getMoviesBtn.addEventListener('click', () => {
        const industry = industrySelect.value;
        const genre = genreSelect.value;

        movieListDiv.innerHTML = '<p>Finding movies for you...</p>';

        // Yeh hamare Java backend API ko call karega
        fetch(`http://localhost:8080/recommendations?industry=${industry}&genre=${genre}`)
            .then(response => response.json())
            .then(movies => {
                movieListDiv.innerHTML = ''; // Purane results saaf karo
                if (movies.length === 0) {
                    movieListDiv.innerHTML = '<p>Sorry, no movies found.</p>';
                } else {
                    const ul = document.createElement('ul');
                    movies.forEach(movie => {
                        const li = document.createElement('li');
                        li.textContent = movie;
                        ul.appendChild(li);
                    });
                    movieListDiv.appendChild(ul);
                }
            })
            .catch(error => {
                console.error('Error fetching movies:', error);
                movieListDiv.innerHTML = '<p>Oops! Something went wrong. Check if your Java server is running.</p>';
            });
    });
});